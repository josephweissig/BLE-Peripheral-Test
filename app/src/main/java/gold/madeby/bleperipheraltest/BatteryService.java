package gold.madeby.bleperipheraltest;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.os.ParcelUuid;

import java.util.UUID;

public class BatteryService extends BLEService {
    private static final UUID BATTERY_SERVICE_UUID = UUID
            .fromString("00002000-a779-4c5f-84a1-ce8591340660");
    private static final UUID BATTERY_LEVEL_UUID = UUID
            .fromString("00002001-a779-4c5f-84a1-ce8591340660");
    private static final String BATTERY_LEVEL_DESC = "The current charge level of the Delphin battery";

    private BluetoothGattService batteryService;
    private BluetoothGattCharacteristic batteryLevelCharacteristic;

    private BLEService.BLEServiceCallback callback;

    public BatteryService(BLEServiceCallback callback) {
        batteryLevelCharacteristic = new BluetoothGattCharacteristic(BATTERY_LEVEL_UUID,
                BluetoothGattCharacteristic.PROPERTY_READ | BluetoothGattCharacteristic.PROPERTY_NOTIFY,
                BluetoothGattCharacteristic.PERMISSION_READ);
        batteryLevelCharacteristic.addDescriptor(BLEManager.getClientCharacteristicConfigurationDescriptor());
        batteryLevelCharacteristic.addDescriptor(BLEManager.getCharacteristicUserDescriptionDescriptor(BATTERY_LEVEL_DESC));
        batteryService = new BluetoothGattService(BATTERY_SERVICE_UUID,
                BluetoothGattService.SERVICE_TYPE_PRIMARY);
        batteryService.addCharacteristic(batteryLevelCharacteristic);
        this.callback = callback;
    }

    public BluetoothGattService getBluetoothGattService() {
        return batteryService;
    }

    public void updateBatteryLevel(int newLevel) {
        batteryLevelCharacteristic.setValue(newLevel, BluetoothGattCharacteristic.FORMAT_UINT8, 0);
    }

    @Override
    public ParcelUuid getServiceUUID() {
        return new ParcelUuid(BATTERY_SERVICE_UUID);
    }

    @Override
    public void notificationsEnabled(BluetoothGattCharacteristic characteristic, boolean indicate) {
        if (characteristic.getUuid() != BATTERY_LEVEL_UUID) {
            return;
        }
        if (indicate) {
            return;
        }
        callback.notificationsEnabled(characteristic);
    }

    @Override
    public void notificationsDisabled(BluetoothGattCharacteristic characteristic) {
        if (characteristic.getUuid() != BATTERY_LEVEL_UUID) {
            return;
        }
        callback.notificationsDisabled(characteristic);
    }
}
