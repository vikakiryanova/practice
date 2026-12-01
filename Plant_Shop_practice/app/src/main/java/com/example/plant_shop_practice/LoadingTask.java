package com.example.plant_shop_practice;

import android.os.AsyncTask;
import android.widget.ProgressBar;
import android.widget.TextView;

public class LoadingTask extends AsyncTask<String, Integer, Integer> {
    private final TextView textViewProgress;
    public LoadingTask(ProgressBar progressBar, TextView textViewProgress, LoadingTaskFinishedListener finishedListener) {
        this.progressBar = progressBar;
        this.textViewProgress = textViewProgress;
        this.finishedListener = finishedListener;
    }
    public interface LoadingTaskFinishedListener {
        void onTaskFinished();
    }

    private final ProgressBar progressBar;
    private final LoadingTaskFinishedListener finishedListener;
    @Override
    protected Integer doInBackground(String... strings) {
        if (resourcesDontAlreadyExist()) {
            downloadResources();
        }
        return 1234;
    }
    private boolean resourcesDontAlreadyExist() {
        return true;
    }
    private void downloadResources() {
        int count = 100;
        for (int i = 0; i <= count; i++) {
            publishProgress(i);
            try {
                Thread.sleep(50);
            } catch (InterruptedException ignore) {
            }
        }
    }
    @Override
    protected void onProgressUpdate(Integer... values) {
        super.onProgressUpdate(values);
        int currentProgress = values[0];
        progressBar.setProgress(currentProgress);
        // Обновляем текст
        textViewProgress.setText(currentProgress + "%");
    }
    @Override
    protected void onPostExecute(Integer result) {
        super.onPostExecute(result);
        finishedListener.onTaskFinished();
    }
}
