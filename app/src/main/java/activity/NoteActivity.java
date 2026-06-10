package com.example.gestionnairenotes.activity;

import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.gestionnairenotes.R;
import com.example.gestionnairenotes.database.NoteDAO;
import com.example.gestionnairenotes.model.Note;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class NoteActivity extends AppCompatActivity {

    private EditText editTitre;
    private EditText editContenu;
    private Button btnSauvegarder;
    private LinearLayout layoutNote;
    private NoteDAO noteDAO;

    private String couleur;
    private int noteId = -1;
    private boolean favoriActuel = false; // ← AJOUT : mémorise l'état favori

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_note);

        editTitre = findViewById(R.id.editTitre);
        editContenu = findViewById(R.id.editContenu);
        btnSauvegarder = findViewById(R.id.btnSauvegarder);
        layoutNote = findViewById(R.id.layoutNote);

        noteDAO = new NoteDAO(this);

        couleur = getIntent().getStringExtra("couleur");
        noteId = getIntent().getIntExtra("note_id", -1);

        layoutNote.setBackgroundColor(Color.parseColor(couleur));

        if (noteId != -1) {
            btnSauvegarder.setText("Modifier");
            chargerNote(noteId);
        } else {
            btnSauvegarder.setText("Créer");
        }

        btnSauvegarder.setOnClickListener(v -> sauvegarder());
    }

    private void chargerNote(int id) {
        for (Note note : noteDAO.getToutesLesNotes()) {
            if (note.getId() == id) {
                editTitre.setText(note.getTitre());
                editContenu.setText(note.getContenu());
                couleur = note.getCouleur();
                favoriActuel = note.isFavori(); // ← AJOUT : récupère l'état favori
                layoutNote.setBackgroundColor(Color.parseColor(couleur));
                break;
            }
        }
    }

    private void sauvegarder() {
        String titre = editTitre.getText().toString().trim();
        String contenu = editContenu.getText().toString().trim();

        if (titre.isEmpty() || contenu.isEmpty()) {
            Toast.makeText(this, "Le titre et le contenu sont obligatoires", Toast.LENGTH_SHORT).show();
            return;
        }

        String date = new SimpleDateFormat("dd MMMM yyyy", Locale.FRENCH).format(new Date());

        if (noteId == -1) {
            // Création
            Note note = new Note(titre, contenu, couleur, false, date);
            noteDAO.ajouterNote(note);
            Toast.makeText(this, "Note créée !", Toast.LENGTH_SHORT).show();
        } else {
            // Modification — on conserve l'état favori
            Note note = new Note(noteId, titre, contenu, couleur, favoriActuel, date); // ← MODIFIÉ
            noteDAO.modifierNote(note);
            Toast.makeText(this, "Note modifiée !", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}