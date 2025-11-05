package com.example.myapplicationukm

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myapplicationukm.model.UKM

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var ukmList: List<UKM>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recyclerView)

        // ✅ Tutup list dengan benar
        ukmList = listOf(
            UKM(
                "Tapak Suci",
                "UKM Tapak Suci adalah unit bela diri kampus yang menanamkan nilai kedisiplinan dan sportivitas.",
                R.drawable.tapaksuci,
                "Unit Kegiatan Mahasiswa (UKM) Tapak Suci Universitas Muhammadiyah Sidoarjo (UMSIDA) adalah organisasi pencak silat yang mewadahi minat mahasiswa dalam bela diri dan pengkaderan Muhammadiyah. Tapak Suci adalah perguruan seni bela diri Indonesia yang berasaskan Islam, bersumber pada Al-Qur'an dan As-Sunnah, serta menjunjung motto \"Dengan iman dan akhlak aku kuat, tanpa iman dan akhlak aku lemah\". \n" +
                        "Informasi Umum\n" +
                        "Lokasi Sekretariat: Kantor Pusat Lantai 2, Kampus Sidowayah, Jl. Mojopahit 666 B, Sidowayah, Celep, Kec. Sidoarjo, Kabupaten Sidoarjo, Jawa Timur 61271.\n" +
                        "Kontak:\n" +
                        "Telepon (Kemahasiswaan): +62-31-8945444.\n" +
                        "Email (Kemahasiswaan): kemahasiswaan@umsida.ac.id.\n" +
                        "Instagram: @tapaksuci_umsida dan @kemahasiswaan_umsida.\n" +
                        "Contact Person Pendaftaran: 0877-7834-5809 (Zain) / 0856-0686-9508 (Dhia). \n" +
                        "Kegiatan dan Prestasi\n" +
                        "UKM Tapak Suci UMSIDA aktif dalam berbagai kegiatan, termasuk latihan rutin, workshop internasional, dan kompetisi pencak silat tingkat regional maupun nasional. Mereka sering meraih prestasi gemilang, seperti juara di ajang Kejuaraan Nasional Pencak Silat dan Kejuaraan Internasional. \n" +
                        "Pendaftaran Anggota Baru \n" +
                        "Pendaftaran anggota baru biasanya dibuka untuk mahasiswa UMSIDA dan umum yang berminat mempelajari beladiri dan nilai-nilai Tapak Suci. Informasi lebih lanjut mengenai persyaratan dan tautan pendaftaran dapat diakses melalui akun Instagram resmi mereka @tapaksuci_umsida. "
            ),
            UKM(
                "ukorda",
                "UKM yang memfasilitasi mahasiswa dalam mengembangkan potensi bela diri dan olahraga.",
                R.drawable.ukorda,
                "Di Universitas Muhammadiyah Sidoarjo (UMSIDA), Unit Kegiatan Mahasiswa (UKM) yang mewadahi minat dan bakat di bidang olahraga dikenal dengan nama UKM Olahraga atau sering disebut UKORDA. UKM ini memiliki beberapa cabang olahraga (cabor) di dalamnya, antara lain: \n" +
                        "Futsal\n" +
                        "Voli\n" +
                        "Basket\n" +
                        "Badminton\n" +
                        "Panahan\n" +
                        "Karate\n" +
                        "Ju-jitsu (termasuk dalam salah satu UKM bela diri yang diminati) \n" +
                        "UKM Olahraga berfungsi sebagai wadah bagi mahasiswa untuk mengembangkan kemampuan fisik, keterampilan, sportivitas, dan mempererat solidaritas antar mahasiswa. \n" +
                        "Untuk informasi lebih lanjut mengenai kegiatan dan cara bergabung, Anda dapat menghubungi Direktorat Kemahasiswaan dan Alumni UMSIDA atau melihat akun media sosial resmi UKM Olahraga UMSIDA: \n" +
                        "Alamat: Kantor Pusat Lantai 2, Kampus Sidowayah Jl. Mojopahit 666 B, Sidoarjo\n" +
                        "Instagram: @kemahasiswaan_umsida atau @ukorda_umsida "
            ),
            UKM(
                "MC V",
                "Himpunan mahasiswa yang berfokus pada pengembangan komunikasi dan media.",
                R.drawable.mcv,
                "MCV UKM Umsida merujuk pada Unit Kegiatan Mahasiswa (UKM) Media Community Visualization di Universitas Muhammadiyah Sidoarjo (Umsida). UKM ini berfokus pada bidang fotografi, desain grafis, dan sinematografi. \n" +
                        "Informasi Seputar MCV UKM Umsida\n" +
                        "Bidang Kegiatan: MCV adalah wadah bagi mahasiswa yang berminat pada dunia media visual, termasuk fotografi, desain grafis, dan produksi film pendek/sinematografi.\n" +
                        "Aktivitas: Mereka rutin mengadakan kegiatan seperti diklat (pendidikan dan pelatihan), upgrading untuk meningkatkan kualitas kepengurusan dan anggota, serta berpartisipasi dalam pameran UKM untuk menyambut mahasiswa baru.\n" +
                        "Tujuan: UKM ini bertujuan untuk mengembangkan minat dan bakat mahasiswa dalam bidang komunikasi visual dan media, serta mencetak kader yang kreatif dan solid.\n" +
                        "Media Sosial: Anda dapat menemukan informasi lebih lanjut dan melihat karya-karya mereka melalui akun Instagram resmi: @mcvumsida. \n" +
                        "Untuk informasi pendaftaran atau kontak person, disarankan untuk mengunjungi langsung sekretariat UKM di lingkungan kampus Umsida atau menghubungi Direktorat Kemahasiswaan dan Alumni (DKA) Umsida. "
            ),
            UKM(
                "IKABAMA",
                "Ikatan Mahasiswa Bahasa dan Sastra untuk mewadahi minat di bidang bahasa.",
                R.drawable.band,
                "IKABAMA UKM UMSIDA adalah Unit Kegiatan Mahasiswa (UKM) Ikatan Band Mahasiswa di Universitas Muhammadiyah Sidoarjo (UMSIDA) yang bergerak di bidang peminatan musik dan band. \n" +
                        "Here's a summary of IKABAMA UMSIDA:\n" +
                        "Focus: IKABAMA concentrates on music, specifically bands, and organizes related activities.\n" +
                        "Events: The UKM is known for hosting music events and concerts. They featured musicians like Fiersa Besari in their 2022 \"I'KONFEST\" (Ikabama Konser dan Festival). They also have regular events, such as Jammingsessions.\n" +
                        "Social Media: They use social media, including Instagram (@ikabama_umsida) and X (@IkabamaUmsida), to share information and recruit new members.\n" +
                        "Location: Their office is at UMSIDA Campus 1, Jl. Majapahit 666B, Sidoarjo. \n" +
                        "In short, IKABAMA is for UMSIDA students who enjoy playing in bands, allowing them to express creativity and participate in organizations. \n" +
                        "\n" +
                        "\n" +
                        "\n"
            ),
            UKM(
                "PSM Surya Nada",
                "Paduan Suara Mahasiswa yang berprestasi di tingkat kampus dan nasional.",
                R.drawable.nyanyi,
                "PSM Suryanada adalah Unit Kegiatan Mahasiswa (UKM) Paduan Suara Mahasiswa Universitas Muhammadiyah Sidoarjo (UMSIDA). \n" +
                        "UKM ini merupakan wadah bagi mahasiswa UMSIDA yang memiliki minat dan bakat dalam dunia tarik suara dan paduan suara. \n" +
                        "Kegiatan dan Prestasi Utama:\n" +
                        "Latihan Rutin: Mengasah keterampilan bernyanyi, membaca partitur, dan teknik vokal lainnya.\n" +
                        "Partisipasi Kompetisi: Aktif mengikuti berbagai festival dan kompetisi paduan suara baik di tingkat nasional maupun internasional. PSM Suryanada UMSIDA bahkan pernah meraih medali perak kategori Folklore dalam kompetisi internasional \"Petra Cantare International Choral Festival\".\n" +
                        "Mengadakan Acara: Menyelenggarakan kegiatan untuk pengembangan diri anggotanya, seperti beauty class untuk menunjang penampilan dan kepercayaan diri saat tampil.\n" +
                        "Open Recruitment: Secara rutin membuka pendaftaran bagi mahasiswa baru atau semester awal yang berminat bergabung. \n" +
                        "PSM Suryanada UMSIDA dikenal sebagai salah satu UKM yang berprestasi dan berkontribusi dalam mengharumkan nama universitas melalui seni musik. "
            ),
            UKM(
                "Teater Ghedek",
                "UKM seni peran yang mengasah kreativitas mahasiswa dalam dunia teater.",
                R.drawable.theater,
                "Unit Kegiatan Mahasiswa (UKM) teater di Universitas Muhammadiyah Sidoarjo (Umsida) dikenal dengan nama UKM Teater Gedhek. Organisasi ini menjadi wadah bagi mahasiswa yang memiliki minat dan bakat di bidang seni peran, penyutradaraan, dan seni pementasan. \n" +
                        "Informasi Kontak\n" +
                        "Anda dapat menghubungi UKM Teater Gedhek melalui informasi berikut: \n" +
                        "Alamat: KEMAHASISWAAN Kantor Pusat Lantai 2, Kampus Sidowayah, Jl. Mojopahit 666 B, Sidowayah, Celep, Kec. Sidoarjo, Kabupaten Sidoarjo, Jawa Timur 61271.\n" +
                        "Instagram: @gedhek.official.\n" +
                        "Email: gedhekteater@gmail.com.\n" +
                        "Telepon: Anda dapat menghubungi Direktorat Kemahasiswaan di +62-31-8945444. \n" +
                        "Kegiatan Utama\n" +
                        "UKM Teater Gedhek dikenal karena melestarikan budaya Indonesia melalui seni drama dengan metode dakwah. Mereka aktif mengadakan berbagai kegiatan, termasuk pementasan seni, untuk memperingati hari jadi mereka. \n" +
                        "Auditorium Umsida\n" +
                        "Untuk pementasan atau kegiatan lainnya, UKM Teater Gedhek sering menggunakan Auditorium KH Ahmad Dahlan di Kampus 1 Umsida. \n" +
                        "Lokasi: Jl. Mojopahit No.666B, Sidoarjo.\n" +
                        "Fasilitas: Auditorium ini dikenal luas, nyaman, dan memiliki fasilitas pendukung seperti videotron dan sound system yang baik."
            ),
            UKM(
                "LSMK PIK M",
                "UKM yang bergerak di bidang kesehatan remaja dan kepedulian sosial.",
                R.drawable.pik,
                "UKM Lingkar Studi Mahasiswa Kreatif (LSMK) \n" +
                        "Fokus: LSMK adalah UKM yang bergerak di bidang studi dan kreativitas mahasiswa. Mereka mengadakan berbagai diklat dan kegiatan untuk mengembangkan potensi kreatif dan kemampuan studi anggotanya.\n" +
                        "Media Sosial: Anda bisa menemukan informasi lebih lanjut melalui akun Instagram resmi mereka di @lsmk.umsida. \n" +
                        "UKM Pusat Informasi dan Konseling Mahasiswa (PIK-M)\n" +
                        "Fokus: PIK-M berfokus pada penyediaan informasi dan layanan konseling sebaya untuk mahasiswa dan remaja di Sidoarjo. Kegiatan mereka meliputi edukasi kesehatan reproduksi, peningkatan keterampilan konselor sebaya, dan pembekalan kemampuan berbagi informasi.\n" +
                        "Tujuan: Membekali remaja dengan pengetahuan tentang isu-isu penting seperti kesehatan reproduksi, pernikahan dini, dan bahaya narkoba, serta mendorong mereka menjadi agen perubahan.\n" +
                        "Media Sosial: Anda bisa menemukan informasi lebih lanjut melalui akun Instagram resmi mereka di @pikmumsida. \n" +
                        "Informasi Umum Umsida\n" +
                        "Alamat Sekretariat UKM: Kampus I Jl. Mojopahit No. 666 B, Sidowayah, Celep, Kec. Sidoarjo, Kabupaten Sidoarjo, Jawa Timur 61215.\n" +
                        "Kontak Umum: +62 851-8379-3309 or email sekretariat@umsida.ac.id. \n" +
                        "Both UKMs are part of the student services under the Directorate of Student Affairs and Alumni Umsida. They aim to support student interests and talents in various fields. \n" +
                        "\n" +
                        "\n" +
                        "\n"
            ),
            UKM(
                "Kewirausahaan",
                "UKM yang mendorong semangat bisnis dan inovasi mahasiswa.",
                R.drawable.wira,
                "UKM Kewirausahaan (KWU) Umsida\n" +
                        "UKM Kewirausahaan adalah wadah utama bagi mahasiswa untuk menyalurkan minat dan bakat dalam berwirausaha. Kegiatan yang dilakukan oleh UKM ini meliputi: \n" +
                        "Pengembangan Kreativitas: Melatih mahasiswa untuk menjadi pribadi yang lebih aktif, kreatif, dan memiliki jiwa kepemimpinan.\n" +
                        "Pelatihan dan Seminar: Mengadakan pelatihan, seminar, dan guest lecture kewirausahaan dengan mengundang wirausahawan ahli untuk berbagi ilmu dan pengalaman.\n" +
                        "Kompetisi: Mengadakan kompetisi bisnis, seperti yang terlihat dari suksesnya penyelenggaraan 2 kompetisi bergengsi tingkat provinsi pada tahun 2025.\n" +
                        "Program Tahunan: Menggelar acara tahunan seperti Musyawarah Besar (Mubes) untuk regenerasi kepemimpinan dan Dies Natalis. \n" +
                        "Fasilitas Pendukung Kewirausahaan\n" +
                        "Selain UKM, Umsida juga menyediakan fasilitas dan program institusional untuk mendukung ekosistem kewirausahaan: \n" +
                        "Entrepreneurship & Business Incubator (EBI): Ini adalah inkubator bisnis resmi Umsida yang berfungsi sebagai wadah untuk mengembangkan ide dan produk bisnis mahasiswa menjadi usaha yang bernilai.\n" +
                        "Program Ipteks bagi Kewirausahaan (IbK): Program ini bertujuan untuk membentuk wirausaha baru yang mandiri melalui pelatihan dan magang bagi tenant (peserta inkubasi).\n" +
                        "Pendampingan dan Mentoring: Melalui hibah inovasi dan inkubator bisnis, mahasiswa mendapatkan pendampingan intensif dari dosen pembimbing (DPL) dan mentor ahli untuk mengatasi tantangan dalam pengembangan bisnis mereka.\n" +
                        "Akses Permodalan: Membantu mahasiswa dalam mencari permodalan usaha secara mandiri, termasuk melalui hibah internal dan investasi. \n" +
                        "Secara keseluruhan, Umsida menciptakan lingkungan yang kondusif bagi mahasiswa untuk belajar, bereksperimen, dan mengembangkan ide bisnis mereka menjadi usaha nyata, dengan dukungan penuh dari UKM Kewirausahaan dan inkubator bisnis yang tersedia."
            )
        )

        // ✅ RecyclerView setup di luar listOf()
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = UKMAdapter(ukmList) { selectedUKM ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("ukm_name", selectedUKM.name)
            intent.putExtra("ukm_desc", selectedUKM.description)
            intent.putExtra("ukm_image", selectedUKM.imageResId)
            intent.putExtra("ukm_fullDesc", selectedUKM.fullDesc) // ✅ bukan sfullDesc
            startActivity(intent)
        }


    }
}
