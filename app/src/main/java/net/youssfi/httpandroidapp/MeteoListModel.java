package net.youssfi.httpandroidapp;

import android.content.Context;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MeteoListModel extends ArrayAdapter<MeteoItem> {
    private List<MeteoItem> listItems;
    private int resource;
    public static Map<String, Integer> images = new HashMap<>();

    static {
        images.put("Clear", R.drawable.clear);
        images.put("Clouds", R.drawable.clouds);
        images.put("Rain", R.drawable.rain);
        images.put("Thunderstorm", R.drawable.thunderstormspng);
        images.put("thunderstormspng", R.drawable.thunderstormspng);
    }

    public MeteoListModel(@NonNull Context context, int resource, List<MeteoItem> data) {
        super(context, resource, data);
        Log.i("Size:", String.valueOf(data.size()));
        this.listItems = data;
        this.resource = resource;
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        Log.i("MyLog", "......................." + position);
        View listItem = convertView;
        if (listItem == null) {
            listItem = LayoutInflater.from(getContext()).inflate(resource, parent, false);
        }
        ImageView imageView = listItem.findViewById(R.id.imageView);
        TextView textViewTempMax = listItem.findViewById(R.id.textViewTempMAX);
        TextView textViewTempMin = listItem.findViewById(R.id.textViewTempMin);
        TextView textViewPression = listItem.findViewById(R.id.textViewPression);
        TextView textViewHumidite = listItem.findViewById(R.id.textViewHumidite);
        TextView textViewDate = listItem.findViewById(R.id.textViewDate);

        MeteoItem item = listItems.get(position);

        String key = item.image;
        if (key != null && images.containsKey(key)) {
            imageView.setImageResource(images.get(key));
        } else {
            imageView.setImageResource(R.drawable.clouds);
        }

        textViewTempMax.setText(String.valueOf(item.tempMax) + " °C");
        textViewTempMin.setText(String.valueOf(item.tempMin) + " °C");
        textViewPression.setText(String.valueOf(item.pression) + " hPa");
        textViewHumidite.setText(String.valueOf(item.humidite) + " %");
        textViewDate.setText(String.valueOf(item.date));

        return listItem;
    }
}
