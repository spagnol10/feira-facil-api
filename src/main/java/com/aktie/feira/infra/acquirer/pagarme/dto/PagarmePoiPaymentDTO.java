package com.aktie.feira.infra.acquirer.pagarme.dto;

import java.util.List;

import jakarta.json.bind.annotation.JsonbProperty;

public class PagarmePoiPaymentDTO {

    private boolean visible;

    @JsonbProperty("display_name")
    private String displayName;

    @JsonbProperty("devices_serial_number")
    private List<String> devicesSerial;

    @JsonbProperty("payment_setup")
    private PagarmePaymentSetupDTO paymentSetup;

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
    }

    public String getDisplayName() {
        return displayName;
    }

    public void setDisplayName(String displayName) {
        this.displayName = displayName;
    }

    public List<String> getDevicesSerial() {
        return devicesSerial;
    }

    public void setDevicesSerial(List<String> devicesSerial) {
        this.devicesSerial = devicesSerial;
    }

    public PagarmePaymentSetupDTO getPaymentSetup() {
        return paymentSetup;
    }

    public void setPaymentSetup(PagarmePaymentSetupDTO paymentSetup) {
        this.paymentSetup = paymentSetup;
    }

}
