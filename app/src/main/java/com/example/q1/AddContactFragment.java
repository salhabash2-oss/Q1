package com.example.q1;



import android.app.NotificationManager;
import android.os.Bundle;
import android.view.*;
import android.widget.*;

import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.room.Room;

public class AddContactFragment extends Fragment {

    EditText etName, etPhone;
    Button btnSave;

    public View onCreateView(LayoutInflater inflater,
                             ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_add_contact,
                container,
                false);

        etName = view.findViewById(R.id.etName);
        etPhone = view.findViewById(R.id.etPhone);
        btnSave = view.findViewById(R.id.btnSave);

        ContactDatabase db = Room.databaseBuilder(
                        getContext(),
                        ContactDatabase.class,
                        "contacts_db")
                .allowMainThreadQueries()
                .build();

        btnSave.setOnClickListener(v -> {

            Contact contact = new Contact();
            contact.name = etName.getText().toString();
            contact.phone = etPhone.getText().toString();

            db.contactDao().insertContact(contact);

            NotificationCompat.Builder builder =
                    new NotificationCompat.Builder(getContext(),"channel1")
                            .setContentTitle("تمت العملية")
                            .setContentText("تم اضافة رقم جديد")
                            .setSmallIcon(R.drawable.ic_launcher_foreground);

            NotificationManager manager =
                    (NotificationManager)getActivity()
                            .getSystemService(getContext().NOTIFICATION_SERVICE);

            manager.notify(2,builder.build());

            Toast.makeText(getContext(),
                    "تم الحفظ",
                    Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}