package gold.madeby.bleperipheraltest;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Binder;
import android.os.IBinder;

public class BLEPeripheralService extends Service {
    private static final String TAG = "BLEPeripheralService";
    private final IBinder binder = new BLEPeripheralBinder();
    BLEManager manager;

    private final BroadcastReceiver batteryReceiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            int level = intent.getIntExtra(BatteryManager.EXTRA_LEVEL, -1);
            int scale = intent.getIntExtra(BatteryManager.EXTRA_SCALE, -1);
            int batteryPct = level * 100 / scale;
            if (manager != null) {
                manager.onBatteryLevelChanged(batteryPct);
            }
        }
    };

    @Override
    public void onDestroy() {
        unregisterReceiver(batteryReceiver);
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        manager = new BLEManager();

        IntentFilter batteryFilter = new IntentFilter();
        batteryFilter.addAction(Intent.ACTION_BATTERY_CHANGED);
        registerReceiver(batteryReceiver, batteryFilter);
        return binder;
    }

    public class BLEPeripheralBinder extends Binder {
        BLEPeripheralService getService() {
            return BLEPeripheralService.this;
        }
    }
}