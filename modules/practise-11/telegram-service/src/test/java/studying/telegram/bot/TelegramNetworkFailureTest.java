package studying.telegram.bot;

import static org.assertj.core.api.Assertions.assertThat;

import java.net.http.HttpConnectTimeoutException;
import java.net.http.HttpTimeoutException;
import org.junit.jupiter.api.Test;

class TelegramNetworkFailureTest {
    @Test
    void classifiesFailuresWithoutLeakingSecretUrisOrMessages() {
        assertThat(TelegramClient.safeFailureCode(new HttpConnectTimeoutException("secret URI")))
                .isEqualTo("TELEGRAM_CONNECT_TIMEOUT");
        assertThat(TelegramClient.safeFailureCode(new HttpTimeoutException("secret URI")))
                .isEqualTo("TELEGRAM_REQUEST_TIMEOUT");
        assertThat(TelegramClient.safeFailureCode(new java.io.IOException("secret URI", new java.net.UnknownHostException())))
                .isEqualTo("TELEGRAM_DNS_ERROR");
        var wrappedDns = new java.net.ConnectException("secret URI");
        wrappedDns.initCause(new java.nio.channels.UnresolvedAddressException());
        assertThat(TelegramClient.safeFailureCode(wrappedDns)).isEqualTo("TELEGRAM_DNS_ERROR");
        assertThat(TelegramClient.safeFailureCode(new javax.net.ssl.SSLException("secret URI")))
                .isEqualTo("TELEGRAM_TLS_ERROR");
        assertThat(TelegramClient.safeFailureCode(new java.net.ConnectException("secret URI")))
                .isEqualTo("TELEGRAM_CONNECTION_FAILED");
    }
}
