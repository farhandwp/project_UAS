package com.example.zoopedia

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class DaftarHewanActivity : AppCompatActivity() {

    private lateinit var adapter: HewanAdapter
    private var dataAsli: List<Hewan> = listOf()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_daftarhewan)

        val tvJudul = findViewById<TextView>(R.id.tvJudulHabitat)
        val rvHewan = findViewById<RecyclerView>(R.id.rvHewan)
        val etSearch = findViewById<EditText>(R.id.etSearch)

        // 1. KODE MENGECILKAN IKON
        val drawable = resources.getDrawable(R.drawable.ic_cari, null)
        val sizeInDp = 20
        val scale = resources.displayMetrics.density
        val sizeInPx = (sizeInDp * scale + 0.5f).toInt()
        drawable.setBounds(0, 0, sizeInPx, sizeInPx)
        etSearch.setCompoundDrawables(drawable, null, null, null)

        // 2. SETUP DATA & RECYCLERVIEW
        val habitat = intent.getStringExtra("EXTRA_HABITAT")
        tvJudul.text = "Hewan $habitat"

        // Ambil data dan saring berdasarkan habitat
        dataAsli = getSemuaDataHewan().filter { it.habitat == habitat }

        adapter = HewanAdapter(dataAsli)
        rvHewan.layoutManager = LinearLayoutManager(this)
        rvHewan.adapter = adapter

        // 3. FUNGSI FILTER SEARCH
        etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                filterData(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun filterData(query: String) {
        val filteredList = dataAsli.filter {
            it.nama.contains(query, ignoreCase = true)
        }
        adapter.updateList(filteredList)
    }

    private fun getSemuaDataHewan(): List<Hewan> {
        return listOf(
            // --- 10 HEWAN DARAT ---
            Hewan("Singa", "Raja hutan yang kuat.", "Singa adalah hewan karnivora yang hidup berkelompok. Mereka dikenal sebagai raja hutan karena keberanian dan kekuatannya.", R.drawable.singa, "Darat", "Sabana, Afrika", "Daging (Zebra, Rusa)", "Singa jantan memiliki surai yang megah", "Raja hutan yang bisa mengaum sangat keras"),
            Hewan("Harimau", "Kucing besar pola loreng.", "Harimau adalah spesies kucing terbesar yang masih hidup. Mereka adalah pemburu soliter yang sangat menjaga wilayah kekuasaannya.", R.drawable.harimau, "Darat", "Hutan Hujan Tropis", "Daging (Babi Hutan, Rusa)", "Perenang yang sangat handal", "Memiliki pola loreng yang unik"),
            Hewan("Gajah", "Mamalia darat terbesar.", "Gajah dikenal karena belalainya yang serbaguna dan gadingnya. Mereka memiliki struktur sosial yang sangat erat dalam kelompoknya.", R.drawable.gajah, "Darat", "Hutan dan Sabana", "Tumbuhan, Buah, Kulit Kayu", "Memiliki ingatan yang sangat luar biasa", "Berkomunikasi lewat infrasonik"),
            Hewan("Jerapah", "Hewan tertinggi di dunia.", "Jerapah memiliki leher yang sangat panjang untuk menjangkau daun di pohon tinggi. Jantung mereka sangat kuat untuk memompa darah ke kepala.", R.drawable.jerapah, "Darat", "Sabana Afrika", "Daun Akasia", "Lidahnya berwarna biru keunguan", "Hanya tidur sekitar 30 menit sehari"),
            Hewan("Panda", "Pemakan bambu dari Tiongkok.", "Panda raksasa adalah simbol konservasi dunia. Meskipun karnivora secara teknis, 99% makanan mereka adalah bambu.", R.drawable.panda, "Darat", "Pegunungan Tiongkok", "Bambu", "Memiliki 'jempol' tambahan di tangan", "Makan hingga 12 jam dalam sehari"),
            Hewan("Zebra", "Kuda liar garis hitam putih.", "Zebra dikenal dengan pola garis-garis tubuhnya. Garis-garis ini berfungsi untuk membingungkan predator dan mengatur suhu tubuh.", R.drawable.zebra, "Darat", "Padang Rumput", "Rumput", "Tidur dalam posisi berdiri", "Garisnya unik seperti sidik jari"),
            Hewan("Kangguru", "Hewan berkantung ahli lompat.", "Kangguru adalah simbol Australia. Mereka menggunakan kaki belakang yang kuat untuk melompat dan ekor besar untuk keseimbangan.", R.drawable.kangguru, "Darat", "Australia", "Rumput dan Tumbuhan", "Tidak bisa berjalan mundur", "Menggunakan ekor sebagai kaki kelima"),
            Hewan("Orangutan", "Kera besar cerdas dari Asia.", "Orangutan menghabiskan sebagian besar waktunya di atas pohon. Mereka adalah primata yang sangat cerdas dalam menggunakan alat.", R.drawable.orangutan, "Darat", "Hutan Kalimantan/Sumatra", "Buah-buahan, Daun", "Berbagi 97% DNA dengan manusia", "Membuat sarang baru setiap malam"),
            Hewan("Serigala", "Pemburu handal berkelompok.", "Serigala hidup dalam kawanan yang sangat terorganisir. Mereka memiliki sistem komunikasi yang kompleks melalui lolongan dan bahasa tubuh.", R.drawable.serigala, "Darat", "Hutan dan Pegunungan", "Daging", "Sangat setia pada pasangannya", "Bisa menempuh jarak jauh saat berburu"),
            Hewan("Badak", "Hewan bercula kulit tebal.", "Badak adalah salah satu mamalia darat terbesar. Meskipun terlihat tangguh, mereka sebenarnya hewan yang pemalu jika tidak merasa terancam.", R.drawable.badak, "Darat", "Hutan Tropis", "Tumbuhan, Cabang Pohon", "Cula terbuat dari keratin (seperti kuku)", "Memiliki kulit yang sangat tebal"),

            // --- 10 HEWAN AIR ---
            Hewan("Lumba-lumba", "Mamalia laut yang cerdas.", "Lumba-lumba berkomunikasi menggunakan sonar. Mereka sering membantu nelayan dan dikenal sebagai penyelamat manusia di laut.", R.drawable.lumba, "Air", "Lautan dan Pesisir", "Ikan dan Cumi-cumi", "Tidur dengan satu mata terbuka", "Mengenali diri mereka sendiri di cermin"),
            Hewan("Hiu", "Predator laut tingkat atas.", "Hiu telah ada di lautan selama jutaan tahun. Mereka memiliki kerangka tulang rawan yang membuat mereka sangat lincah saat berburu.", R.drawable.hiu, "Air", "Samudra dan Laut Dalam", "Ikan, Anjing Laut", "Tidak memiliki tulang sejati", "Memiliki indra penciuman yang sangat tajam"),
            Hewan("Paus Biru", "Makhluk terbesar di bumi.", "Paus biru adalah hewan terbesar yang pernah ada di bumi. Meskipun besar, mereka hanya memakan krill atau udang-udang kecil.", R.drawable.paus, "Air", "Samudra Antartika/Arktik", "Krill (Udang Kecil)", "Lidahnya seberat satu ekor gajah", "Jantungnya sebesar mobil kecil"),
            Hewan("Kuda Laut", "Ikan unik berenang tegak.", "Kuda laut memiliki bentuk kepala seperti kuda. Hal yang unik adalah kuda laut jantan yang bertugas mengandung dan melahirkan.", R.drawable.kudalaut, "Air", "Terumbu Karang", "Plankton dan Udang Kecil", "Bisa menggerakkan mata secara mandiri", "Tidak memiliki lambung untuk makanan"),
            Hewan("Gurita", "Hewan cerdas delapan lengan.", "Gurita tidak memiliki tulang belakang, memungkinkan mereka masuk ke celah sempit. Mereka sangat cerdas dalam memecahkan teka-teki.", R.drawable.gurita, "Air", "Terumbu Karang/Dasar Laut", "Kepiting dan Udang", "Memiliki tiga jantung dan darah biru", "Bisa menyamar menyesuaikan warna tempat"),
            Hewan("Penyu", "Kura-kura laut umur panjang.", "Penyu adalah pengembara samudra. Mereka melakukan migrasi ribuan mil antara tempat mencari makan dan pantai tempat bertelur.", R.drawable.penyu, "Air", "Perairan Tropis", "Alga dan Ubur-ubur", "Bisa hidup lebih dari 100 tahun", "Cangkangnya menyatu dengan tulang belakang"),
            Hewan("Ubur-ubur", "Makhluk transparan tanpa otak.", "Ubur-ubur telah ada di laut selama lebih dari 500 juta tahun. Sebagian besar tubuh mereka terdiri dari air dan sel penyengat.", R.drawable.ubur, "Air", "Semua Lautan", "Plankton dan Ikan Kecil", "Terdiri dari 95% air", "Beberapa jenis bisa bercahaya (bioluminesensi)"),
            Hewan("Ikan Badut", "Ikan berwarna cerah di anemon.", "Dikenal lewat film 'Finding Nemo', ikan ini hidup dalam anemon laut yang menyengat. Mereka memiliki lapisan lendir pelindung.", R.drawable.nemo, "Air", "Anemon Laut, Pasifik", "Alga dan Zooplankton", "Kebal terhadap sengatan anemon", "Semua ikan badut terlahir sebagai jantan"),
            Hewan("Anjing Laut", "Mamalia ahli menyelam.", "Anjing laut adalah mamalia yang menghabiskan banyak waktu di air untuk mencari makan. Mereka memiliki lapisan lemak tebal (blubber).", R.drawable.anjinglaut, "Air", "Pesisir Pantai/Daerah Dingin", "Ikan dan Cumi-cumi", "Bisa menahan napas selama 2 jam", "Tidur di darat maupun di dalam air"),
            Hewan("Pari Manta", "Ikan pari raksasa laut.", "Pari Manta terlihat seperti burung yang terbang di dalam air. Mereka adalah salah satu ikan terbesar dengan otak yang sangat berkembang.", R.drawable.pari, "Air", "Perairan Tropis dan Subtropis", "Plankton", "Rasio otak terbesar di antara ikan", "Tidak memiliki ekor penyengat berbahaya"),

            // --- 10 HEWAN UDARA ---
            Hewan("Elang", "Burung pemangsa tajam.", "Elang adalah simbol kekuatan di banyak negara. Mereka memiliki paruh yang kuat dan cakar tajam untuk menangkap mangsa.", R.drawable.elang, "Udara", "Pegunungan dan Tebing", "Mamalia Kecil, Ikan", "Penglihatan 8 kali lebih tajam dari manusia", "Bisa melihat mangsa dari jarak 2 mil"),
            Hewan("Burung Hantu", "Pemburu malam tanpa suara.", "Burung hantu adalah pemburu nokturnal yang efisien. Bulu mereka didesain khusus agar tidak bersuara saat terbang mengejar mangsa.", R.drawable.bhantu, "Udara", "Hutan dan Bangunan Tua", "Tikus dan Serangga", "Leher bisa berputar hingga 270 derajat", "Wajahnya berfungsi seperti piringan radar"),
            Hewan("Kakaktua", "Burung cerdas peniru suara.", "Kakaktua dikenal karena jambulnya yang bisa digerakkan dan kemampuannya meniru suara manusia. Mereka sangat sosial dan setia.", R.drawable.kakatua, "Udara", "Hutan Tropis", "Biji-bijian, Buah", "Bisa hidup hingga usia 60 tahun", "Memiliki paruh yang sangat kuat"),
            Hewan("Albatros", "Penguasa samudra sayap lebar.", "Albatros menghabiskan sebagian besar hidupnya di atas laut. Mereka bisa terbang ribuan mil tanpa mengepakkan sayap sekali pun.", R.drawable.albatros, "Udara", "Lautan Selatan", "Cumi-cumi dan Ikan", "Bentang sayap terlebar di dunia", "Bisa tidur sambil terbang di udara"),
            Hewan("Cendrawasih", "Burung surga dari Papua.", "Burung ini terkenal karena keindahan bulunya dan tarian kawin yang spektakuler. Mereka adalah kebanggaan dari wilayah Papua, Indonesia.", R.drawable.cendrawasih, "Udara", "Hutan Hujan Papua", "Buah-buahan dan Serangga", "Dijuluki sebagai Burung Surga", "Memiliki lebih dari 40 spesies unik"),
            Hewan("Kelelawar", "Satu-satunya mamalia terbang.", "Kelelawar adalah hewan nokturnal yang sangat penting bagi ekosistem. Mereka membantu penyerbukan bunga dan memakan serangga hama.", R.drawable.kelelawar, "Udara", "Gua dan Pohon Tua", "Buah dan Serangga", "Gunakan ekolokasi untuk navigasi", "Tidur dengan posisi menggantung terbalik"),
            Hewan("Kolibri", "Burung terkecil terbang cepat.", "Kolibri adalah satu-satunya burung yang bisa terbang mundur. Mereka memiliki metabolisme yang sangat cepat dan harus sering makan.", R.drawable.kolibri, "Udara", "Taman Bunga dan Hutan", "Nektar Bunga", "Jantung berdetak 1.200 kali per menit", "Kepakan sayapnya mencapai 80 kali per detik"),
            Hewan("Bangau", "Burung berkaki panjang migrasi.", "Bangau sering ditemukan di lahan basah. Mereka melakukan perjalanan migrasi yang sangat jauh untuk menghindari musim dingin.", R.drawable.bangau, "Udara", "Lahan Basah dan Danau", "Katak, Ikan, Serangga", "Berdiri satu kaki untuk menjaga suhu tubuh", "Membuat sarang besar di tempat tinggi"),
            Hewan("Pelikan", "Burung air kantung paruh besar.", "Pelikan menggunakan kantung paruhnya untuk menyerok ikan dari air. Kantung ini sangat elastis dan bisa menampung banyak air.", R.drawable.pelikan, "Udara", "Pesisir Pantai dan Danau", "Ikan", "Kantung paruh menampung 11 liter air", "Termasuk burung terbang yang sangat berat"),
            Hewan("Rajawali", "Pemburu besar simbol kekuatan.", "Rajawali memiliki kemampuan terbang yang sangat tinggi. Mereka sering membangun sarang di tempat yang sangat sulit dijangkau.", R.drawable.rajawali, "Udara", "Pegunungan dan Hutan Luas", "Ikan, Kelinci, Ular", "Sarangnya bisa seberat 1 ton", "Melambangkan keberanian dan kebebasan")
        )
    }
}