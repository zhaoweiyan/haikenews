package com.luck.picture.lib.widget.bottomsheetbehavior;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.luck.picture.lib.R;

/**
 * @author admin on 2018/9/11.
 */
public final class PictureBaseAdapter extends RecyclerView.Adapter<PictureBaseAdapter.ViewHolder> implements View.OnClickListener {
    private final LayoutInflater inflater;

    public PictureBaseAdapter(LayoutInflater inflater) {
        this.inflater = inflater;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View view = inflater.inflate(R.layout.list_item_picture_base, viewGroup, false);
        ViewGroup.MarginLayoutParams params = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        params.width = viewGroup.getWidth() - viewGroup.getPaddingLeft() - viewGroup.getPaddingRight()
                - params.leftMargin - params.rightMargin;
        if (params.width < 0) {
            params.width = ViewGroup.LayoutParams.MATCH_PARENT;
        }
        view.setLayoutParams(params);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder viewHolder, int position) {

        viewHolder.itemView.setTag(position);
        viewHolder.itemView.setOnClickListener(this);
    }

    @Override
    public int getItemCount() {
        return 10;
    }

    @Override
    public void onClick(View v) {
        int position = (int) v.getTag();
    }


    class ViewHolder extends RecyclerView.ViewHolder {
        TextView vName;

        ViewHolder(View itemView) {
            super(itemView);
            vName = itemView.findViewById(R.id.name);
        }
    }
}
