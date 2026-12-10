package com.hung.warehouse_management_system.service.impl;

import com.hung.warehouse_management_system.config.properties.CloudinaryProperties;
import com.hung.warehouse_management_system.dto.media.CloudinarySignatureResponse;
import com.hung.warehouse_management_system.exception.custom.MediaNotConfiguredException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestClient;

import java.util.Map;
import java.util.TreeMap;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.content;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withServerError;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

class CloudinaryMediaServiceImplTest {

    private static CloudinaryProperties configuredProps() {
        return new CloudinaryProperties("demo-cloud", "123456", "my-secret", "warehouse/products");
    }

    @Test
    void createUploadSignature_returnsValidSha1Signature() {
        var service = new CloudinaryMediaServiceImpl(configuredProps());

        CloudinarySignatureResponse response = service.createUploadSignature();

        assertThat(response.cloudName()).isEqualTo("demo-cloud");
        assertThat(response.apiKey()).isEqualTo("123456");
        assertThat(response.folder()).isEqualTo("warehouse/products");
        assertThat(response.timestamp()).isPositive();
        assertThat(response.signature()).matches("^[0-9a-f]{40}$");

        Map<String, String> expectedParams = new TreeMap<>();
        expectedParams.put("folder", "warehouse/products");
        expectedParams.put("timestamp", String.valueOf(response.timestamp()));
        assertThat(response.signature())
                .isEqualTo(CloudinaryMediaServiceImpl.sign(expectedParams, "my-secret"));
    }

    @Test
    void createUploadSignature_throwsWhenNotConfigured() {
        var unconfigured = new CloudinaryProperties("", "", "", "");
        var service = new CloudinaryMediaServiceImpl(unconfigured);

        assertThatThrownBy(service::createUploadSignature)
                .isInstanceOf(MediaNotConfiguredException.class)
                .hasMessageContaining("Cloudinary is not configured");
    }

    @Test
    void validateImageUrl_acceptsBlankOrMatchingCloudinaryHttpsUrl() {
        var service = new CloudinaryMediaServiceImpl(configuredProps());

        assertThatCode(() -> service.validateImageUrl(null)).doesNotThrowAnyException();
        assertThatCode(() -> service.validateImageUrl("   ")).doesNotThrowAnyException();
        assertThatCode(() -> service.validateImageUrl(
                "https://res.cloudinary.com/demo-cloud/image/upload/v1/warehouse/products/apple.jpg"))
                .doesNotThrowAnyException();
    }

    @Test
    void validateImageUrl_rejectsInsecureOrForeignUrls() {
        var service = new CloudinaryMediaServiceImpl(configuredProps());

        assertThatThrownBy(() -> service.validateImageUrl(
                "http://res.cloudinary.com/demo-cloud/image/upload/apple.jpg"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.validateImageUrl(
                "https://evil.example.com/demo-cloud/image/upload/apple.jpg"))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> service.validateImageUrl(
                "https://res.cloudinary.com/other-cloud/image/upload/apple.jpg"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void deleteImage_postsDestroyFormToCloudinary() {
        RestClient.Builder builder = RestClient.builder();
        MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
        var service = new CloudinaryMediaServiceImpl(configuredProps(), builder.build());

        server.expect(requestTo("https://api.cloudinary.com/v1_1/demo-cloud/image/destroy"))
                .andExpect(method(HttpMethod.POST))
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_FORM_URLENCODED))
                .andRespond(withSuccess("{\"result\":\"ok\"}", MediaType.APPLICATION_JSON));

        service.deleteImage("warehouse/products/apple");

        server.verify();
    }

    @Test
    void deleteImage_swallowsRemoteFailureWithoutThrowing() {
        RestClient.Builder builder = RestClient.builder();
        MockRestServiceServer server = MockRestServiceServer.bindTo(builder).build();
        var service = new CloudinaryMediaServiceImpl(configuredProps(), builder.build());

        server.expect(requestTo("https://api.cloudinary.com/v1_1/demo-cloud/image/destroy"))
                .andRespond(withServerError());

        assertThatCode(() -> service.deleteImage("warehouse/products/apple"))
                .doesNotThrowAnyException();
        server.verify();
    }
}
