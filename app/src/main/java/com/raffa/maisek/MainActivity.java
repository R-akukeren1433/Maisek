package com.raffa.maisek;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.*;

import java.util.Locale;

public class MainActivity extends Activity {
    private static final int BG = Color.rgb(16, 11, 28);
    private static final int SURFACE = Color.rgb(29, 20, 48);
    private static final int PRIMARY = Color.rgb(135, 59, 222);
    private static final int ACCENT = Color.rgb(182, 140, 255);
    private static final int TEXT = Color.rgb(248, 244, 255);
    private static final int MUTED = Color.rgb(184, 169, 204);

    private LinearLayout root, content, bottomBar;
    private String currentTab = "Home";
    private String username = "Raffa";
    private boolean signedIn = false;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(BG);
        getWindow().setNavigationBarColor(BG);
        showWelcome();
    }

    private GradientDrawable shape(int color, int radius) {
        GradientDrawable d = new GradientDrawable();
        d.setColor(color);
        d.setCornerRadius(dp(radius));
        return d;
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView t = new TextView(this);
        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);
        if (bold) t.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return t;
    }

    private LinearLayout column() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    private LinearLayout row() {
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    private void addSpace(LinearLayout parent, int height) {
        View v = new View(this);
        parent.addView(v, new LinearLayout.LayoutParams(1, dp(height)));
    }

    private TextView button(String label, boolean primary, View.OnClickListener listener) {
        TextView b = text(label, 14, TEXT, true);
        b.setGravity(Gravity.CENTER);
        b.setPadding(dp(16), dp(13), dp(16), dp(13));
        b.setBackground(shape(primary ? PRIMARY : SURFACE, 14));
        b.setOnClickListener(listener);
        return b;
    }

    private void showWelcome() {
        root = column();
        root.setPadding(dp(24), dp(40), dp(24), dp(24));
        root.setBackgroundColor(BG);
        root.setGravity(Gravity.CENTER_VERTICAL);
        TextView logo = text("♫", 54, ACCENT, true);
        logo.setGravity(Gravity.CENTER);
        root.addView(logo, new LinearLayout.LayoutParams(-1, dp(80)));
        TextView title = text("MAISEK", 32, TEXT, true);
        title.setGravity(Gravity.CENTER);
        root.addView(title);
        TextView tagline = text("YOUR MUSIC. YOUR IDENTITY.", 11, ACCENT, true);
        tagline.setGravity(Gravity.CENTER);
        root.addView(tagline);
        addSpace(root, 38);
        TextView intro = text("Temukan musik baru, bagikan review, dan bangun identitas musikmu.", 16, MUTED, false);
        intro.setGravity(Gravity.CENTER);
        root.addView(intro);
        addSpace(root, 28);
        TextView enter = button("Mulai jelajahi Maisek", true, v -> {
            signedIn = true;
            showMain();
        });
        root.addView(enter, new LinearLayout.LayoutParams(-1, -2));
        addSpace(root, 12);
        TextView note = text("Versi awal · Mode demo lokal", 12, MUTED, false);
        note.setGravity(Gravity.CENTER);
        root.addView(note);
        setContentView(root);
    }

    private void showMain() {
        root = column();
        root.setBackgroundColor(BG);
        content = column();
        content.setPadding(dp(18), dp(18), dp(18), dp(12));
        ScrollView scroll = new ScrollView(this);
        scroll.setFillViewport(true);
        scroll.addView(content);
        root.addView(scroll, new LinearLayout.LayoutParams(-1, 0, 1));
        bottomBar = row();
        bottomBar.setPadding(dp(5), dp(8), dp(5), dp(8));
        bottomBar.setBackgroundColor(SURFACE);
        root.addView(bottomBar, new LinearLayout.LayoutParams(-1, dp(64)));
        setContentView(root);
        renderTab(currentTab);
    }

    private void renderTab(String tab) {
        currentTab = tab;
        content.removeAllViews();
        bottomBar.removeAllViews();

        String[] tabs = {"Home", "Explore", "Create", "Games", "Profile"};
        String[] icons = {"⌂", "⌕", "+", "♧", "●"};
        for (int i = 0; i < tabs.length; i++) {
            final String selected = tabs[i];
            LinearLayout item = column();
            item.setGravity(Gravity.CENTER);
            TextView icon = text(icons[i], 21, selected.equals(tab) ? ACCENT : MUTED, true);
            icon.setGravity(Gravity.CENTER);
            TextView label = text(tabs[i], 10, selected.equals(tab) ? ACCENT : MUTED, selected.equals(tab));
            label.setGravity(Gravity.CENTER);
            item.addView(icon);
            item.addView(label);
            item.setOnClickListener(v -> renderTab(selected));
            bottomBar.addView(item, new LinearLayout.LayoutParams(0, -1, 1));
        }

        switch (tab) {
            case "Home": home(); break;
            case "Explore": explore(); break;
            case "Create": createReview(); break;
            case "Games": games(); break;
            case "Profile": profile(); break;
        }
    }

    private void header(String title, String subtitle) {
        content.addView(text("MAISEK  ♫", 12, ACCENT, true));
        addSpace(content, 12);
        content.addView(text(title, 27, TEXT, true));
        addSpace(content, 4);
        content.addView(text(subtitle, 13, MUTED, false));
        addSpace(content, 20);
    }

    private void card(String title, String desc, String tag) {
        LinearLayout box = column();
        box.setPadding(dp(16), dp(15), dp(16), dp(15));
        box.setBackground(shape(SURFACE, 18));
        TextView small = text(tag.toUpperCase(Locale.ROOT), 10, ACCENT, true);
        box.addView(small);
        addSpace(box, 7);
        box.addView(text(title, 17, TEXT, true));
        addSpace(box, 5);
        box.addView(text(desc, 13, MUTED, false));
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(-1, -2);
        p.bottomMargin = dp(12);
        content.addView(box, p);
    }

    private void home() {
        header("Good music, good mood.", "Temukan cerita di balik setiap lagu.");
        card("Lagu pilihan hari ini", "Midnight City · M83\nJelajahi lagu yang sedang ramai dibicarakan.", "Daily pick");
        content.addView(text("Trending reviews", 19, TEXT, true));
        addSpace(content, 10);
        card("After Hours", "The Weeknd · ★ 9.2/10\nAtmosfer gelap dengan produksi yang kuat.", "Album review");
        card("Birds of a Feather", "Billie Eilish · ★ 8.8/10\nReview komunitas Maisek.", "Popular track");
        card("Mulai perjalanan musikmu", "Cari lagu, tulis review pertama, dan ikuti pengguna lain.", "Welcome");
    }

    private void explore() {
        header("Explore", "Cari musik dan komunitas baru.");
        EditText search = new EditText(this);
        search.setSingleLine(true);
        search.setHint("Cari lagu, artis, atau album");
        search.setHintTextColor(MUTED);
        search.setTextColor(TEXT);
        search.setPadding(dp(14), dp(10), dp(14), dp(10));
        search.setBackground(shape(SURFACE, 14));
        content.addView(search, new LinearLayout.LayoutParams(-1, dp(50)));
        addSpace(content, 18);
        card("Populer minggu ini", "Lihat lagu yang paling banyak direview.", "Charts");
        card("Pop", "Pop hits dan rilisan terbaru.", "Genre");
        card("Indie", "Musik independen dan alternatif.", "Genre");
        card("R&B", "Nuansa soul, rhythm, dan blues.", "Genre");
        card("Catatan", "Pencarian katalog online akan diaktifkan setelah penyedia data musik dihubungkan.", "Coming soon");
    }

    private void createReview() {
        header("Create review", "Bagikan pendapatmu tentang sebuah lagu.");
        EditText track = field("Judul lagu");
        EditText artist = field("Nama artis");
        EditText rating = field("Rating 1–10");
        rating.setInputType(2);
        EditText review = field("Tulis review musikmu...");
        review.setMinLines(4);
        review.setGravity(Gravity.TOP);
        content.addView(track);
        addSpace(content, 10);
        content.addView(artist);
        addSpace(content, 10);
        content.addView(rating);
        addSpace(content, 10);
        content.addView(review);
        addSpace(content, 14);
        content.addView(button("Publikasikan review", true, v -> {
            String song = track.getText().toString().trim();
            String by = artist.getText().toString().trim();
            String score = rating.getText().toString().trim();
            String body = review.getText().toString().trim();
            if (song.isEmpty() || by.isEmpty() || score.isEmpty() || body.isEmpty()) {
                toast("Lengkapi semua kolom terlebih dahulu.");
                return;
            }
            try {
                int n = Integer.parseInt(score);
                if (n < 1 || n > 10) {
                    toast("Rating harus antara 1 sampai 10.");
                    return;
                }
            } catch (NumberFormatException ex) {
                toast("Rating harus berupa angka 1–10.");
                return;
            }
            toast("Review berhasil dibuat dalam sesi demo.");
            renderTab("Home");
        }));
        addSpace(content, 12);
        content.addView(text("Versi demo menyimpan tampilan sementara. Akun dan review online membutuhkan backend.", 12, MUTED, false));
    }

    private EditText field(String hint) {
        EditText e = new EditText(this);
        e.setTextColor(TEXT);
        e.setHintTextColor(MUTED);
        e.setHint(hint);
        e.setPadding(dp(14), dp(11), dp(14), dp(11));
        e.setBackground(shape(SURFACE, 13));
        return e;
    }

    private void games() {
        header("Music games", "Uji pengetahuan musikmu.");
        card("Music Roulette", "Pilih genre dan dapatkan tantangan lagu secara acak.", "Game");
        card("Blind Test", "Tebak judul lagu dari cuplikan audio berlisensi.", "Coming soon");
        card("Music Battle", "Bandingkan dua lagu dan pilih favoritmu.", "Coming soon");
        card("Music Trivia", "Jawab pertanyaan tentang artis dan album.", "Coming soon");
    }

    private void profile() {
        header("Your music identity", "Profil komunitas Maisek.");
        card(username, "Member Maisek · Musik adalah cerita.", "Profile");
        card("0 Followers", "Pengikut yang mengikuti aktivitas musikmu.", "Social");
        card("Your favorites", "Lagu favorit akan muncul di sini setelah fitur katalog aktif.", "Collection");
        card("Your reviews", "Review musik yang kamu publikasikan.", "Activity");
        content.addView(button("Keluar dari demo", false, v -> {
            signedIn = false;
            currentTab = "Home";
            showWelcome();
        }));
    }

    private void toast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}
