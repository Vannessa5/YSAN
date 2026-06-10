package za.co.boston.ysnapp.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import za.co.boston.ysnapp.R;
import za.co.boston.ysnapp.models.Participant;

public class ParticipantAdapter extends RecyclerView.Adapter<ParticipantAdapter.ParticipantViewHolder> {

    private final List<Participant> participants;

    public ParticipantAdapter(List<Participant> participants) {
        this.participants = participants;
    }

    @NonNull
    @Override
    public ParticipantViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_participant, parent, false);
        return new ParticipantViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ParticipantViewHolder holder, int position) {
        Participant participant = participants.get(position);

        holder.txtName.setText(participant.getParticipantName());
        holder.txtEmail.setText("Email: " + participant.getContactEmail());
        holder.txtPhone.setText("Phone: " + participant.getContactPhone());
    }

    @Override
    public int getItemCount() {
        return participants != null ? participants.size() : 0;
    }

    static class ParticipantViewHolder extends RecyclerView.ViewHolder {
        TextView txtName, txtEmail, txtPhone;

        ParticipantViewHolder(@NonNull View itemView) {
            super(itemView);
            txtName = itemView.findViewById(R.id.txtParticipantName);
            txtEmail = itemView.findViewById(R.id.txtParticipantEmail);
            txtPhone = itemView.findViewById(R.id.txtParticipantPhone);
        }
    }
}
