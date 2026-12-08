package org.opensearch.repositories.gcs;

import org.opensearch.common.settings.MockSecureSettings;
import org.opensearch.common.settings.Settings;
import org.opensearch.test.OpenSearchTestCase;

public class ProxyAuthenticatorTests extends OpenSearchTestCase {


    public void testSetAuthForProxyCalls() {
        final var secureSettings = new MockSecureSettings();
        secureSettings.setString("gcs.client.proxy.username", "user");


        final var settings = Settings.builder()
            .setSecureSettings(secureSettings)
            .build();
        GoogleCloudStorageService googleCloudStorageService = new GoogleCloudStorageService();
        googleCloudStorageService.refreshAndClearCache(GoogleCloudStorageClientSettings.load(settings));
    }

}
