package io.github.earlln.earllnfit;

import android.os.Bundle;
import com.getcapacitor.BridgeActivity;
import io.github.earlln.earllnfit.update.AppUpdater;

public class MainActivity extends BridgeActivity {
    /** 새 버전을 찾는 GitHub 저장소 (Releases 의 APK) */
    private static final String UPDATE_REPO = "earlln/EarllnCore";

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        AppUpdater.checkOnLaunch(this, UPDATE_REPO);
    }

    @Override
    public void onResume() {
        super.onResume();
        AppUpdater.onResume(this); // '설치 허용' 설정에서 돌아오면 이어서 설치
    }
}
