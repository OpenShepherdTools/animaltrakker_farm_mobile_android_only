package com.weyr_associates.animaltrakkerfarmmobile;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.preference.ListPreference;
import android.util.AttributeSet;

import java.util.Set;


public class BluetoothPrinterDevicePreference extends ListPreference {
	public BluetoothPrinterDevicePreference(Context context, AttributeSet attrs) {
		super(context, attrs);

		BluetoothAdapter bta = BluetoothAdapter.getDefaultAdapter();
		
		if (bta != null) { //We have bluetooth support, we can continue
			Set<BluetoothDevice> pairedDevices = bta.getBondedDevices(); //TODO: BLUETOOTH_CONNECT
			CharSequence[] entries = new CharSequence[pairedDevices.size()];
			CharSequence[] entryValues = new CharSequence[pairedDevices.size()];
			int i = 0;
			for (BluetoothDevice dev : pairedDevices) {
				entries[i] = dev.getName(); //TODO: BLUETOOTH_CONNECT
				entryValues[i] = dev.getAddress();
				i++;
			}
			setEntries(entries);
			setEntryValues(entryValues);
		}
	}

	public BluetoothPrinterDevicePreference(Context context) {
		this(context, null);
	}

}
