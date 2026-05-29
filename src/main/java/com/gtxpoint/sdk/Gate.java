package com.ztxpoint.sdk;

import javax.crypto.NoSuchPaddingException;
import java.security.NoSuchAlgorithmException;

/**
 * Class for communicate with our
 */
public class Gate
{
    /**
     * com.ztxpoint.sdk.SignatureHandler instance for check signature
     */
    private SignatureHandler signatureHandler;

    /**
     * com.ztxpoint.sdk.PaymentPage instance for build payment URL
     */
    private PaymentPage paymentPageUrlBuilder;

    /**
     * com.ztxpoint.sdk.Gate constructor
     * @param secret site salt
     */
    public Gate(String secret) throws NoSuchPaddingException, NoSuchAlgorithmException {
        signatureHandler = new SignatureHandler(secret);
        paymentPageUrlBuilder = new PaymentPage(signatureHandler, Encryptor.getInstance());
    }

    /**
     * Method build encrypted payment URL
     * @param url string url for open PP
     * @param payment com.ztxpoint.sdk.Payment instance with payment params
     * @return string URL that you can use for redirect on payment page
     */
    public String getPurchasePaymentPageUrl(String url, Payment payment) {
        return paymentPageUrlBuilder.getUrl(url, payment);
    }

    /**
     * Method build encrypted URL
     *
     * @param url string url for open PP
     * @param payment Payment instance with payment params
     * @param encryptKey String Encryption key
     * @return string cipher URL that you can use for redirect on payment page
     */
    public String getPurchasePaymentPageCipherUrl(String url, Payment payment, String encryptKey) throws Exception {
        return paymentPageUrlBuilder.getCipherUrl(url, payment, encryptKey);
    }

    /**
     * Method for handling callback
     * @param data raw callback data in JSON format
     * @return com.ztxpoint.sdk.Callback instance
     * @throws ProcessException throws when signature is invalid
     */
    public Callback handleCallback(String data) throws ProcessException {
        return new Callback(data, signatureHandler);
    }
}
