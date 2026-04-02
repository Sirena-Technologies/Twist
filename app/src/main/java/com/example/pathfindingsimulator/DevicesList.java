package com.example.pathfindingsimulator;

import android.annotation.SuppressLint;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import androidx.appcompat.app.AlertDialog;

import androidx.appcompat.app.AppCompatActivity;

import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.MulticastSocket;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

public class DevicesList extends AppCompatActivity {
    List<String> DeviceIPs = new ArrayList();
    List<String> DeviceNames = new ArrayList();
    TextView availableDevices;
    ListView devicesList;
    setDeviceList setIt;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView((int) R.layout.activity_devices_list);
       this.devicesList = (ListView) findViewById(R.id.list);
       this.availableDevices = (TextView) findViewById(R.id.tv_availableDevices);
        final SwipeRefreshLayout swipeRefreshLayout = (SwipeRefreshLayout) findViewById(R.id.swipelayout);
        this.availableDevices.setText("scanning for devices...");
        new DiscoverTask().execute(new Void[0]);
        this.setIt = new setDeviceList();
        this.devicesList.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                if (DevicesList.this.availableDevices.getText().equals("Available Devices")) {
                    Intent gridActivity = new Intent(DevicesList.this, GridActivity.class);
                    gridActivity.putExtra("ip_add1", DevicesList.this.DeviceIPs.get(i));
                    DevicesList.this.startActivity(gridActivity);
                    DevicesList.this.finish();
                }
            }
        });

        swipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() {
            public void onRefresh() {
                swipeRefreshLayout.setRefreshing(true);
                DevicesList.this.DeviceNames.clear();
                DevicesList.this.DeviceIPs.clear();
                DevicesList.this.devicesList.setAdapter((ListAdapter) null);
                DevicesList.this.availableDevices.setText("scanning for devices...");
                new DiscoverTask().execute(new Void[0]);
                new Handler().postDelayed(new Runnable() {
                    public void run() {
                        swipeRefreshLayout.setRefreshing(false);
                    }
                }, 500);
            }
        });
    }

    class setDeviceList extends BaseAdapter {
        setDeviceList() {
        }

        public int getCount() {
            DevicesList.this.availableDevices.setText("Available Devices");
            if (DevicesList.this.DeviceNames.size() < 1) {
                DevicesList.this.availableDevices.setText("No Devices Found");
            }
            return DevicesList.this.DeviceNames.size();
        }

        public Object getItem(int i) {
            return null;
        }

        public long getItemId(int i) {
            return 0;
        }

        public View getView(int i, View view, ViewGroup viewGroup) {
            View view2 = DevicesList.this.getLayoutInflater().inflate(R.layout.list_layout, (ViewGroup) null);
            ((TextView) view2.findViewById(R.id.tv_name)).setText(DevicesList.this.DeviceNames.get(i));
            ((TextView) view2.findViewById(R.id.tv_ip)).setText(DevicesList.this.DeviceIPs.get(i));
            return view2;

        }
    }

    private class DiscoverTask extends AsyncTask<Void, Void, Void> {
        private DiscoverTask() {
        }

        /* access modifiers changed from: protected */
        public Void doInBackground(Void... voids) {
            try {
                InetAddress group = InetAddress.getByName("239.255.255.250");
                MulticastSocket s = new MulticastSocket(1800);
                s.joinGroup(group);
                s.send(new DatagramPacket("M-SEARCH * HTTP/1.1\\r\\n".getBytes(), "M-SEARCH * HTTP/1.1\\r\\n".length(), group, 1800));
                byte[] buf = new byte[1000];
                s.setSoTimeout(1000);
                DatagramPacket recv = new DatagramPacket(buf, buf.length);
                s.receive(recv);
                boolean finished = false;
                while (!finished) {
                    try {
                        s.receive(recv);
                        String received = new String(recv.getData()).substring(0, recv.getLength());
                        if (received.contains("DeviceName:")) {
                            String DeviceName = received.split("DeviceName:")[1].split("\r\n")[0];
                            Log.d("DeviceName", DeviceName);
                            DevicesList.this.DeviceNames.add(DeviceName);
                            DevicesList.this.DeviceIPs.add(recv.getAddress().toString().replace("/", ""));
                        }
                    } catch (SocketTimeoutException e) {
                        finished = true;
                    }
                }
                return null;
            } catch (UnknownHostException e2) {
                e2.printStackTrace();
                return null;
            } catch (IOException e3) {
                e3.printStackTrace();
                return null;
            }
        }

        /* access modifiers changed from: protected */
        public void onPostExecute(Void aVoid) {
            super.onPostExecute(aVoid);
            DevicesList.this.devicesList.setAdapter(DevicesList.this.setIt);
        }
    }

    @SuppressLint("MissingSuperCall")
    public void onBackPressed() {
        AlertDialog.Builder alertDialog = new AlertDialog.Builder(this);
        alertDialog.setTitle((CharSequence) "Leave Application?");
        alertDialog.setMessage((CharSequence) "Are you sure you want to leave the application?");
        alertDialog.setIcon((int) R.mipmap.ic_launcher);
        alertDialog.setPositiveButton((CharSequence) "Yes", (DialogInterface.OnClickListener) new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                DevicesList.this.finish();
            }
        });
        alertDialog.setNegativeButton((CharSequence) "No", (DialogInterface.OnClickListener) new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.cancel();
            }
        });
        alertDialog.show();
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_devicelist, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() != R.id.Refresh) {
            return super.onOptionsItemSelected(item);
        }
        this.DeviceNames.clear();
        this.DeviceIPs.clear();
        this.devicesList.setAdapter((ListAdapter) null);
        this.availableDevices.setText("scanning for devices...");
        new DiscoverTask().execute(new Void[0]);
        return true;
    }
}
