package com.fortitude.shamsulkarim.ieltsfordory.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;
import static org.mockito.Mockito.when;

public class ConnectivityHelperTest {

    private Context mockContext;
    private ConnectivityManager mockConnectivityManager;
    private NetworkInfo mockNetworkInfo;

    @Before
    public void setUp() {
        mockContext = Mockito.mock(Context.class);
        mockConnectivityManager = Mockito.mock(ConnectivityManager.class);
        mockNetworkInfo = Mockito.mock(NetworkInfo.class);

        // By default, Context returns the mocked ConnectivityManager
        when(mockContext.getSystemService(Context.CONNECTIVITY_SERVICE))
                .thenReturn(mockConnectivityManager);
    }

    @Test
    public void isConnectedToNetwork_ReturnsTrue_WhenConnected() {
        when(mockConnectivityManager.getActiveNetworkInfo()).thenReturn(mockNetworkInfo);
        when(mockNetworkInfo.isConnectedOrConnecting()).thenReturn(true);

        boolean result = ConnectivityHelper.isConnectedToNetwork(mockContext);

        assertTrue("Should return true when network is connected", result);
    }

    @Test
    public void isConnectedToNetwork_ReturnsTrue_WhenConnecting() {
        when(mockConnectivityManager.getActiveNetworkInfo()).thenReturn(mockNetworkInfo);
        // isConnectedOrConnecting handles both states, so mock returning true
        when(mockNetworkInfo.isConnectedOrConnecting()).thenReturn(true);

        boolean result = ConnectivityHelper.isConnectedToNetwork(mockContext);

        assertTrue("Should return true when network is connecting", result);
    }

    @Test
    public void isConnectedToNetwork_ReturnsFalse_WhenDisconnected() {
        when(mockConnectivityManager.getActiveNetworkInfo()).thenReturn(mockNetworkInfo);
        when(mockNetworkInfo.isConnectedOrConnecting()).thenReturn(false);

        boolean result = ConnectivityHelper.isConnectedToNetwork(mockContext);

        assertFalse("Should return false when network is disconnected", result);
    }

    @Test
    public void isConnectedToNetwork_ReturnsFalse_WhenNoActiveNetwork() {
        when(mockConnectivityManager.getActiveNetworkInfo()).thenReturn(null);

        boolean result = ConnectivityHelper.isConnectedToNetwork(mockContext);

        assertFalse("Should return false when there is no active network", result);
    }

    @Test
    public void isConnectedToNetwork_ReturnsFalse_WhenConnectivityManagerIsNull() {
        when(mockContext.getSystemService(Context.CONNECTIVITY_SERVICE)).thenReturn(null);

        boolean result = ConnectivityHelper.isConnectedToNetwork(mockContext);

        assertFalse("Should return false when ConnectivityManager is null", result);
    }
}
