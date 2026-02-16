package gold.madeby.bleperipheraltest;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.content.Context;
import android.util.Log;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

public class BLEManager implements BLEService.BLEServiceCallback {
    private static final String TAG = "BLEManager";
    private static final UUID CHARACTERISTIC_USER_DESC_UUID = UUID
            .fromString("");
    private static final UUID CLIENT_CHARACTERISTIC_CONFIGURATION_UUID = UUID
            .fromString("");

    private BatteryService batteryService;

    public static BluetoothGattDescriptor getClientCharacteristicConfigurationDescriptor() {
        BluetoothGattDescriptor descriptor = new BluetoothGattDescriptor(CLIENT_CHARACTERISTIC_CONFIGURATION_UUID,
                (BluetoothGattDescriptor.PERMISSION_READ | BluetoothGattDescriptor.PERMISSION_WRITE));
        descriptor.setValue(new byte[]{0, 0});
        return descriptor;
    }

    public static BluetoothGattDescriptor getCharacteristicUserDescriptionDescriptor(String defaultValue) {
        BluetoothGattDescriptor descriptor = new BluetoothGattDescriptor(CHARACTERISTIC_USER_DESC_UUID,
                (BluetoothGattDescriptor.PERMISSION_READ | BluetoothGattDescriptor.PERMISSION_WRITE));
        try {
            descriptor.setValue(defaultValue.getBytes(StandardCharsets.UTF_8));
        } finally {
            return descriptor;
        }
    }

    BLEManager() {
        this.batteryService = new BatteryService(this);
    }

    public void onBatteryLevelChanged(int batteryLevel) {
        batteryService.updateBatteryLevel(batteryLevel);
    }

    // region BLEServiceCallback methods
    @Override
    public void notificationsEnabled(BluetoothGattCharacteristic characteristic) {
        Log.e(TAG, "Notifications enabled for " + characteristic.getUuid());
    }

    @Override
    public void notificationsDisabled(BluetoothGattCharacteristic characteristic) {
        Log.e(TAG, "Notifications disabled for " + characteristic.getUuid());
    }
    // endregion
}
