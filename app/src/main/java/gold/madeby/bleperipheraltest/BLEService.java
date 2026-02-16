package gold.madeby.bleperipheraltest;

import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.os.ParcelUuid;

public abstract class BLEService {
    public abstract BluetoothGattService getBluetoothGattService();

    public abstract ParcelUuid getServiceUUID();

    public int writeCharacteristic(BluetoothGattCharacteristic characteristic, int offset, byte[] value) {
        throw new UnsupportedOperationException("Method writeCharacteristic not overridden");
    }

    public void notificationsDisabled(BluetoothGattCharacteristic characteristic) {
        throw new UnsupportedOperationException("Method notificationsDisabled not overridden");
    }

    public void notificationsEnabled(BluetoothGattCharacteristic characteristic, boolean indicate) {
        throw new UnsupportedOperationException("Method notificationsEnabled not overridden");
    }

    public interface BLEServiceCallback {
        void notificationsEnabled(BluetoothGattCharacteristic characteristic);
        void notificationsDisabled(BluetoothGattCharacteristic characteristic);
    }
}
