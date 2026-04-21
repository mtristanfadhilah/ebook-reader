package com.app.ebookreader.data.repository

import android.graphics.Color
import com.app.ebookreader.data.model.*

object BookRepository {

    private val sampleChapters1 = listOf(
        Chapter(1, "Awal Petualangan", """
Matahari baru saja terbit ketika Arya melangkah keluar dari gubuknya yang kecil di tepi hutan Everwood. Embun pagi masih menempel di dedaunan, menciptakan kilau keperakan yang memesona. Hari ini berbeda dari hari-hari sebelumnya—hari ini adalah hari ia telah lama nantikan.

Selama dua puluh tahun hidupnya, Arya hanya mengenal desa kecil Meadowbrook. Tapi peta tua yang ia temukan di loteng kakeknya telah mengubah segalanya. Peta itu menunjukkan lokasi Kristal Kehidupan yang legendaris, artefak yang konon mampu menyembuhkan segala penyakit.

Ibunya terbaring sakit selama tiga tahun terakhir. Para tabib telah menyerah. Tapi Arya belum.

Ia mengikat bekal di punggungnya—roti kering, air dalam labu, dan pedang tua pemberian ayahnya yang telah tiada. Di sakunya tersimpan peta berharga itu, terlipat rapi dalam kain sutra.

"Aku akan kembali, Bu," bisiknya ke arah rumah, meski tahu sang ibu tidak bisa mendengarnya dari sini.

Langkahnya mantap memasuki hutan. Petualangan sesungguhnya dimulai.
        """, 1),
        Chapter(2, "Hutan Berbisik", """
Hutan Everwood hidup dengan suara-suara yang aneh. Dedaunan berbisik meski tak ada angin. Akar-akar pohon seolah bergerak mengikuti langkah Arya. Ia tidak takut—kakeknya pernah bercerita bahwa hutan ini dilindungi oleh roh-roh purba yang bersahabat dengan mereka yang berhati tulus.

Tiga jam berjalan, Arya tiba di persimpangan yang disebutkan peta. Di sana duduk seorang tua dengan janggut putih panjang, sedang memainkan seruling bambu.

"Kamu mencari Kristal Kehidupan," ucap orang tua itu tanpa menoleh. Bukan pertanyaan.

Arya terhenti. "Bagaimana kau tahu?"

"Hutan tahu segalanya, nak." Orang tua itu akhirnya menatapnya. Matanya berwarna emas—tidak biasa, tidak manusiawi. "Nama ku Eldran. Aku penjaga jalan ini sudah tiga ratus tahun."

"Tiga ratus—" Arya menelan ludah.

"Kamu boleh melanjutkan," kata Eldran, "tapi harus tahu: ada tiga ujian yang menantimu. Keberanian, kebijaksanaan, dan pengorbanan. Apakah kamu siap?"

Arya mengepalkan tangannya. Wajah ibunya terbayang di benaknya.

"Aku siap."
        """, 45),
        Chapter(3, "Ujian Pertama", """
Ujian pertama datang dalam bentuk jurang yang dalam. Jembatan kayu telah lapuk dan runtuh, hanya tersisa beberapa papan yang bergelantungan di tali-tali yang hampir putus.

Di seberang jurang, seekor rubah kecil terjebak, kakinya terperangkap di akar yang menjulur. Ia mengerang kesakitan, matanya memohon kepada Arya.

Arya mengamati situasinya. Tali di pinggangnya hanya cukup untuk satu perjalanan penyeberangan. Jika ia menyeberang untuk menyelamatkan rubah, ia mungkin tidak bisa kembali dengan selamat—beban tambahan bisa memutus tali rapuh itu.

Tapi meninggalkan makhluk hidup dalam kesulitan... bukan itu yang diajarkan ayahnya.

Ia mengambil keputusan. Dengan hati-hati, ia melintasi jembatan reot itu, setiap langkah diiringi derit menyeramkan. Di seberang, ia membebaskan rubah dari jeratan akar.

Rubah itu menjilat tangannya, lalu—ajaibnya—berbicara.

"Terima kasih, manusia berhati besar. Aku Vex, rubah peri. Sebagai balasan, aku akan menemanimu dalam perjalanan ini."

Arya tersenyum. Mungkin tidak sendirian adalah hadiah terbaik yang bisa ia dapatkan.
        """, 89)
    )

    private val sampleChapters2 = listOf(
        Chapter(1, "Pertemuan di Café Senja", """
Hujan turun deras ketika Nadia berlari masuk ke dalam Café Senja, rambutnya basah kuyup dan napasnya tersengal. Ia tidak berencana mampir—tujuannya adalah kantor di ujung jalan—tapi sepatu hak tingginya tidak dirancang untuk melawan hujan badai.

Café itu kecil tapi hangat. Aroma kopi dan kayu bakar menyambut. Hanya ada beberapa pelanggan—sepasang lansia yang mengobrol pelan, seorang mahasiswa dengan laptop, dan...

Seorang pria di sudut yang menatapnya langsung dengan ekspresi terkejut seolah ia melihat hantu.

Nadia membeku.

Raka.

Lima tahun. Lima tahun sejak malam hujan terakhir itu, malam ketika semuanya berakhir dengan kata-kata yang tidak bisa ditarik kembali. Lima tahun sejak ia berjanji pada dirinya sendiri untuk tidak pernah melihat wajah itu lagi.

Dan sekarang wajah itu ada di sini, di café kecil ini, di kota yang seharusnya cukup besar untuk mereka berdua tanpa harus bertemu.

"Nadia," suaranya sama persis seperti yang selalu ia dengar dalam mimpi-mimpi yang tidak ia inginkan.

Ia harus pergi. Tapi hujan di luar semakin deras, dan kakinya seolah tidak mau bergerak.
        """, 1),
        Chapter(2, "Lima Tahun Lalu", """
Orang bilang waktu menyembuhkan segalanya. Nadia tidak percaya itu—waktu hanya membuat luka terasa lebih dalam karena memberi kesempatan pada ingatan untuk tumbuh akar.

Ia ingat malam itu dengan presisi yang menyakitkan. Restoran mewah yang Raka pilih untuk merayakan ulang tahun pernikahan kedua mereka. Gaun merah yang ia beli khusus. Rasa bahagia yang menggelembung di dadanya sepanjang perjalanan ke sana.

Dan kemudian: telepon itu. Raka yang bergegas keluar dengan alasan "pekerjaan mendesak." Nadia yang duduk sendirian di meja untuk dua, memakan roti pembuka yang menjadi dingin, menunggu satu jam, dua jam.

Ia tidak menangis malam itu. Ia terlalu kecewa untuk menangis.

Ketika Raka pulang tengah malam, membawa maaf dan penjelasan tentang klien besar yang tidak bisa ditinggalkan, Nadia sudah memutuskan.

"Kita tidak bisa terus seperti ini," katanya dengan tenang.

"Nadia—"

"Pekerjaanmu selalu prioritas pertama. Aku lelah menjadi nomor dua dalam hidupmu."

Itu tidak sepenuhnya adil—ia tahu itu sekarang. Tapi malam itu, ia terlalu terluka untuk adil.
        """, 52)
    )

    private val sampleChapters3 = listOf(
        Chapter(1, "Kamar 13", """
Tidak ada yang mau tinggal di kamar 13 Hotel Grand Noir.

Bukan karena takhayul semata—meski angka itu memang membawa kesan sial—tapi karena tiga tamu yang menginap di sana dalam dua tahun terakhir semuanya ditemukan meninggal dengan cara yang tidak bisa dijelaskan.

Yang pertama: jantung berhenti tiba-tiba. Pria sehat berusia empat puluh tahun.
Yang kedua: tenggelam di bathub yang terisi hanya setengah.
Yang ketiga: ditemukan duduk tegak di kursi berhadapan dengan cermin, mata terbuka, senyum di wajah—meninggal dalam tidur, kata dokter, meski tidak ada yang percaya.

Detektif Maya Santoso berdiri di depan pintu kamar 13, koper di tangan kanannya, badge di saku kirinya.

"Ini gila," muttter rekannya, Bimo, dari belakangnya.

"Justru itu," Maya tersenyum tipis. "Kalau tidak gila, tidak seru." Ia memasukkan kartu kunci. Lampu hijau menyala.

Pintu terbuka.

Kamar itu gelap, tapi bukan kegelapan biasa. Ada sesuatu yang... berat tentang udara di dalamnya. Parfum lama dan sesuatu yang tidak bisa ia namai.

Maya melangkah masuk.

Di cermin besar di hadapannya, sekilas ia melihat bayangan—tapi bukan bayangannya sendiri.
        """, 1),
        Chapter(2, "Arsip yang Terlupakan", """
Maya tidak tidur malam pertama itu. Bukan karena takut—ia sudah melatih dirinya untuk tidak takut—tapi karena pikirannya terus berputar di sekitar satu pertanyaan: apa yang menghubungkan tiga korban itu?

Saat fajar menyingsing, ia duduk di meja kamar dengan tiga folder tebal di hadapannya. Rekam jejak para korban yang ia kumpulkan sebelum datang ke sini.

Korban pertama: pengusaha properti. Tidak ada keluarga dekat.
Korban kedua: profesor sejarah dari universitas. Spesialisasi: bangunan bersejarah.
Korban ketiga: arkeolog. Baru pulang dari ekspedisi di Peru.

Pengusaha properti. Profesor sejarah. Arkeolog.

Maya menggaruk kepalanya. Apa hubungannya?

Ia membuka laptop dan mulai mencari. Hotel Grand Noir dibangun tahun 1887, memiliki sejarah panjang sebagai tempat pertemuan kalangan elit. Kamar 13 sendiri—

Ia berhenti.

Kamar 13 dulunya bukan kamar tamu. Selama puluhan tahun, ia adalah ruang arsip pribadi pemilik pertama hotel, seorang kolektor bernama Cornelius Blackwood.

Cornelius Blackwood yang menghilang tanpa jejak tahun 1923.

Maya menutup laptopnya perlahan. Di cermin, ia melihat bayangannya sendiri.

Hanya bayangannya sendiri. Kali ini.
        """, 67)
    )

    private val books = mutableListOf(
        Book(
            id = 1,
            title = "Penjaga Kristal",
            author = "Rian Mahardika",
            genre = Genre.ADVENTURE,
            coverColor = 0xFF1A3A5C.toInt(),
            coverAccentColor = 0xFFE8A020.toInt(),
            description = "Arya, seorang pemuda desa, memulai perjalanan berbahaya melewati hutan ajaib dan rintangan misterius demi menemukan Kristal Kehidupan yang dapat menyembuhkan ibunya.",
            totalPages = 342,
            currentPage = 89,
            soundProfile = SoundProfile.ADVENTURE,
            chapters = sampleChapters1,
            rating = 4.8f,
            coverEmoji = "⚔️"
        ),
        Book(
            id = 2,
            title = "Hujan di Café Senja",
            author = "Larasati Dewi",
            genre = Genre.ROMANCE,
            coverColor = 0xFF8B2252.toInt(),
            coverAccentColor = 0xFFFFB3C6.toInt(),
            description = "Pertemuan tak terduga antara Nadia dan Raka di sebuah café di hari hujan memaksa mereka menghadapi masa lalu yang belum selesai dan pertanyaan tentang cinta yang tidak pernah benar-benar pergi.",
            totalPages = 285,
            currentPage = 52,
            soundProfile = SoundProfile.ROMANTIC,
            chapters = sampleChapters2,
            rating = 4.6f,
            coverEmoji = "🌹"
        ),
        Book(
            id = 3,
            title = "Kamar 13",
            author = "Hendro Wijaya",
            genre = Genre.MYSTERY,
            coverColor = 0xFF1C1C2E.toInt(),
            coverAccentColor = 0xFF7B2FBE.toInt(),
            description = "Detektif Maya Santoso menyamar sebagai tamu untuk memecahkan misteri kematian beruntun di kamar 13 Hotel Grand Noir—dan menemukan rahasia yang lebih gelap dari yang ia bayangkan.",
            totalPages = 398,
            currentPage = 0,
            soundProfile = SoundProfile.MYSTERIOUS,
            chapters = sampleChapters3,
            rating = 4.9f,
            coverEmoji = "🔍"
        ),
        Book(
            id = 4,
            title = "Bintang Terakhir",
            author = "Dimas Prayoga",
            genre = Genre.SCI_FI,
            coverColor = 0xFF0A0A2E.toInt(),
            coverAccentColor = 0xFF00D4FF.toInt(),
            description = "Di tahun 2387, ketika matahari mulai padam, pilot muda Zara harus memimpin misi mustahil menemukan sumber energi baru di ujung galaksi sebelum umat manusia punah.",
            totalPages = 456,
            currentPage = 0,
            soundProfile = SoundProfile.DRAMATIC,
            chapters = listOf(
                Chapter(1, "Matahari yang Sekarat", "Di tahun 2387, para ilmuwan terbaik bumi telah mengkonfirmasi apa yang selama ini mereka takutkan: matahari sedang sekarat, jauh lebih cepat dari prediksi manapun...", 1),
                Chapter(2, "Misi Akhir", "Pilot Zara Novak tidak pernah membayangkan namanya akan tercatat dalam sejarah. Ia hanya ingin terbang. Tapi ketika Komandan Yue menawarkan misi itu...", 78)
            ),
            rating = 4.7f,
            coverEmoji = "🚀"
        ),
        Book(
            id = 5,
            title = "Bangkit dari Abu",
            author = "Sari Kusuma",
            genre = Genre.INSPIRATION,
            coverColor = 0xFF2D5A27.toInt(),
            coverAccentColor = 0xFFFFD700.toInt(),
            description = "Kisah nyata perjalanan seorang pengusaha muda yang bangkit dari kebangkrutan total, kehilangan keluarga, dan kegagalan beruntun untuk menemukan makna sejati dari kesuksesan.",
            totalPages = 231,
            currentPage = 180,
            soundProfile = SoundProfile.CALM,
            chapters = listOf(
                Chapter(1, "Titik Terendah", "Ada titik dalam hidup ketika kamu berdiri di tepi jurang—bukan jurang nyata, tapi jurang yang jauh lebih berbahaya: jurang keputusasaan...", 1),
                Chapter(2, "Satu Langkah", "Recovery bukan tentang melompat kembali ke puncak. Itu tentang satu langkah kecil. Satu hari. Satu keputusan...", 89),
                Chapter(3, "Tujuan Baru", "Sukses yang aku kejar dulu adalah milik orang lain. Rumah besar, mobil mewah, angka di rekening. Aku baru menyadari: itu bukan impianku...", 156)
            ),
            rating = 4.5f,
            coverEmoji = "🌟"
        ),
        Book(
            id = 6,
            title = "Labirin Waktu",
            author = "Putri Amelia",
            genre = Genre.SCI_FI,
            coverColor = 0xFF2C0A4A.toInt(),
            coverAccentColor = 0xFFFF6B35.toInt(),
            description = "Seorang fisikawan menemukan cara memanipulasi waktu, tapi setiap perubahan kecil di masa lalu menciptakan konsekuensi yang tidak terduga dan berbahaya di masa kini.",
            totalPages = 389,
            currentPage = 0,
            soundProfile = SoundProfile.DRAMATIC,
            chapters = listOf(
                Chapter(1, "Penemuan", "Tidak ada yang tahu persis kapan Dr. Elara menemukan bahwa waktu bisa dilipat seperti kertas...", 1)
            ),
            rating = 4.4f,
            coverEmoji = "⏳"
        )
    )

    fun getAllBooks(): List<Book> = books.toList()

    fun getBooksByGenre(genre: Genre): List<Book> {
        return if (genre == Genre.ALL) books.toList()
        else books.filter { it.genre == genre }
    }

    fun getBookById(id: Int): Book? = books.find { it.id == id }

    fun getLastReadBook(): Book? = books.filter { it.currentPage > 0 }.maxByOrNull { it.currentPage }

    fun updateProgress(bookId: Int, page: Int) {
        val index = books.indexOfFirst { it.id == bookId }
        if (index != -1) {
            books[index] = books[index].copy(currentPage = page)
        }
    }

    fun getReadingProgress(book: Book): Float {
        return if (book.totalPages > 0) book.currentPage.toFloat() / book.totalPages else 0f
    }
}