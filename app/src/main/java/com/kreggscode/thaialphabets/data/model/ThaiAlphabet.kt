package com.kreggscode.thaialphabets.data.model

data class ThaiAlphabet(
    val character: String,
    val name: String,
    val romanization: String,
    val englishName: String,
    val type: AlphabetType,
    val exampleWord: String,
    val exampleWordEnglish: String,
    val exampleWordRomanization: String,
    val description: String
)

enum class AlphabetType {
    CONSONANT,
    VOWEL,
    TONE_MARK
}

// Thai Consonants (44 consonants)
val thaiConsonants = listOf(
    ThaiAlphabet("ก", "ก ไก่", "gor gai", "G as in 'go'", AlphabetType.CONSONANT, "ไก่", "chicken", "gai", "Middle class consonant"),
    ThaiAlphabet("ข", "ข ไข่", "khor khai", "K as in 'kite'", AlphabetType.CONSONANT, "ไข่", "egg", "khai", "High class consonant"),
    ThaiAlphabet("ฃ", "ฃ ขวด", "khor khuat", "K (obsolete)", AlphabetType.CONSONANT, "ขวด", "bottle", "khuat", "High class consonant (obsolete)"),
    ThaiAlphabet("ค", "ค ควาย", "khor khwai", "K as in 'key'", AlphabetType.CONSONANT, "ควาย", "buffalo", "khwai", "Low class consonant"),
    ThaiAlphabet("ฅ", "ฅ คน", "khor khon", "K (obsolete)", AlphabetType.CONSONANT, "คน", "person", "khon", "Low class consonant (obsolete)"),
    ThaiAlphabet("ฆ", "ฆ ระฆัง", "khor rakhang", "K as in 'king'", AlphabetType.CONSONANT, "ระฆัง", "bell", "rakhang", "Low class consonant"),
    ThaiAlphabet("ง", "ง งู", "ngor ngu", "NG as in 'sing'", AlphabetType.CONSONANT, "งู", "snake", "ngu", "Low class consonant"),
    ThaiAlphabet("จ", "จ จาน", "jor jan", "J as in 'jump'", AlphabetType.CONSONANT, "จาน", "plate", "jan", "Middle class consonant"),
    ThaiAlphabet("ฉ", "ฉ ฉิ่ง", "chor ching", "CH as in 'church'", AlphabetType.CONSONANT, "ฉิ่ง", "cymbal", "ching", "High class consonant"),
    ThaiAlphabet("ช", "ช ช้าง", "chor chang", "CH as in 'chair'", AlphabetType.CONSONANT, "ช้าง", "elephant", "chang", "Low class consonant"),
    ThaiAlphabet("ซ", "ซ โซ่", "sor so", "S as in 'sun'", AlphabetType.CONSONANT, "โซ่", "chain", "so", "Low class consonant"),
    ThaiAlphabet("ฌ", "ฌ เฌอ", "chor choe", "CH (rare)", AlphabetType.CONSONANT, "เฌอ", "tree", "choe", "Low class consonant"),
    ThaiAlphabet("ญ", "ญ หญิง", "yor ying", "Y as in 'yes'", AlphabetType.CONSONANT, "หญิง", "woman", "ying", "Low class consonant"),
    ThaiAlphabet("ฎ", "ฎ ชฎา", "dor chada", "D as in 'dog'", AlphabetType.CONSONANT, "ชฎา", "headdress", "chada", "Middle class consonant"),
    ThaiAlphabet("ฏ", "ฏ ปฏัก", "tor patak", "T as in 'top'", AlphabetType.CONSONANT, "ปฏัก", "goad", "patak", "Middle class consonant"),
    ThaiAlphabet("ฐ", "ฐ ฐาน", "thor than", "TH as in 'think'", AlphabetType.CONSONANT, "ฐาน", "base", "than", "High class consonant"),
    ThaiAlphabet("ฑ", "ฑ มณโฑ", "thor montho", "TH (rare)", AlphabetType.CONSONANT, "มณโฑ", "Montho", "montho", "Low class consonant"),
    ThaiAlphabet("ฒ", "ฒ ผู้เฒ่า", "thor phu thao", "TH (rare)", AlphabetType.CONSONANT, "ผู้เฒ่า", "old person", "phu thao", "Low class consonant"),
    ThaiAlphabet("ณ", "ณ เณร", "nor nen", "N as in 'no'", AlphabetType.CONSONANT, "เณร", "novice", "nen", "Low class consonant"),
    ThaiAlphabet("ด", "ด เด็ก", "dor dek", "D as in 'day'", AlphabetType.CONSONANT, "เด็ก", "child", "dek", "Middle class consonant"),
    ThaiAlphabet("ต", "ต เต่า", "tor tao", "T as in 'tea'", AlphabetType.CONSONANT, "เต่า", "turtle", "tao", "Middle class consonant"),
    ThaiAlphabet("ถ", "ถ ถุง", "thor thung", "TH as in 'thing'", AlphabetType.CONSONANT, "ถุง", "bag", "thung", "High class consonant"),
    ThaiAlphabet("ท", "ท ทหาร", "thor thahan", "TH as in 'that'", AlphabetType.CONSONANT, "ทหาร", "soldier", "thahan", "Low class consonant"),
    ThaiAlphabet("ธ", "ธ ธง", "thor thong", "TH as in 'the'", AlphabetType.CONSONANT, "ธง", "flag", "thong", "Low class consonant"),
    ThaiAlphabet("น", "น หนู", "nor nu", "N as in 'new'", AlphabetType.CONSONANT, "หนู", "mouse", "nu", "Low class consonant"),
    ThaiAlphabet("บ", "บ ใบไม้", "bor baimai", "B as in 'boy'", AlphabetType.CONSONANT, "ใบไม้", "leaf", "baimai", "Middle class consonant"),
    ThaiAlphabet("ป", "ป ปลา", "por pla", "P as in 'pen'", AlphabetType.CONSONANT, "ปลา", "fish", "pla", "Middle class consonant"),
    ThaiAlphabet("ผ", "ผ ผึ้ง", "phor phueng", "PH as in 'phone'", AlphabetType.CONSONANT, "ผึ้ง", "bee", "phueng", "High class consonant"),
    ThaiAlphabet("ฝ", "ฝ ฝา", "for fa", "F as in 'fun'", AlphabetType.CONSONANT, "ฝา", "lid", "fa", "High class consonant"),
    ThaiAlphabet("พ", "พ พาน", "phor phan", "P as in 'put'", AlphabetType.CONSONANT, "พาน", "tray", "phan", "Low class consonant"),
    ThaiAlphabet("ฟ", "ฟ ฟัน", "for fan", "F as in 'fan'", AlphabetType.CONSONANT, "ฟัน", "teeth", "fan", "Low class consonant"),
    ThaiAlphabet("ภ", "ภ สำเภา", "phor samphao", "PH as in 'photo'", AlphabetType.CONSONANT, "สำเภา", "junk", "samphao", "Low class consonant"),
    ThaiAlphabet("ม", "ม ม้า", "mor ma", "M as in 'man'", AlphabetType.CONSONANT, "ม้า", "horse", "ma", "Low class consonant"),
    ThaiAlphabet("ย", "ย ยักษ์", "yor yak", "Y as in 'yes'", AlphabetType.CONSONANT, "ยักษ์", "giant", "yak", "Low class consonant"),
    ThaiAlphabet("ร", "ร เรือ", "ror ruea", "R as in 'run'", AlphabetType.CONSONANT, "เรือ", "boat", "ruea", "Low class consonant"),
    ThaiAlphabet("ล", "ล ลิง", "lor ling", "L as in 'love'", AlphabetType.CONSONANT, "ลิง", "monkey", "ling", "Low class consonant"),
    ThaiAlphabet("ว", "ว แหวน", "wor waen", "W as in 'water'", AlphabetType.CONSONANT, "แหวน", "ring", "waen", "Low class consonant"),
    ThaiAlphabet("ศ", "ศ ศาลา", "sor sala", "S as in 'see'", AlphabetType.CONSONANT, "ศาลา", "pavilion", "sala", "High class consonant"),
    ThaiAlphabet("ษ", "ษ ฤๅษี", "sor rue si", "S (rare)", AlphabetType.CONSONANT, "ฤๅษี", "hermit", "rue si", "High class consonant"),
    ThaiAlphabet("ส", "ส เสือ", "sor suea", "S as in 'sit'", AlphabetType.CONSONANT, "เสือ", "tiger", "suea", "High class consonant"),
    ThaiAlphabet("ห", "ห หีบ", "hor hip", "H as in 'hat'", AlphabetType.CONSONANT, "หีบ", "chest", "hip", "High class consonant"),
    ThaiAlphabet("ฬ", "ฬ จุฬา", "lor jula", "L (rare)", AlphabetType.CONSONANT, "จุฬา", "kite", "jula", "Low class consonant"),
    ThaiAlphabet("อ", "อ อ่าง", "or ang", "silent/glottal", AlphabetType.CONSONANT, "อ่าง", "basin", "ang", "Middle class consonant"),
    ThaiAlphabet("ฮ", "ฮ นกฮูก", "hor nok huk", "H as in 'house'", AlphabetType.CONSONANT, "นกฮูก", "owl", "nok huk", "Low class consonant")
)

// Thai Vowels
val thaiVowels = listOf(
    ThaiAlphabet("อะ", "สระอะ", "sara a", "short 'a'", AlphabetType.VOWEL, "กะ", "ka", "ka", "Short vowel"),
    ThaiAlphabet("อา", "สระอา", "sara aa", "long 'aa'", AlphabetType.VOWEL, "กา", "crow", "kaa", "Long vowel"),
    ThaiAlphabet("อิ", "สระอิ", "sara i", "short 'i'", AlphabetType.VOWEL, "กิ", "ki", "ki", "Short vowel"),
    ThaiAlphabet("อี", "สระอี", "sara ii", "long 'ee'", AlphabetType.VOWEL, "กี", "kee", "kee", "Long vowel"),
    ThaiAlphabet("อึ", "สระอึ", "sara ue", "short 'ue'", AlphabetType.VOWEL, "กึ", "kue", "kue", "Short vowel"),
    ThaiAlphabet("อื", "สระอื", "sara uue", "long 'ue'", AlphabetType.VOWEL, "กื", "kuue", "kuue", "Long vowel"),
    ThaiAlphabet("อุ", "สระอุ", "sara u", "short 'u'", AlphabetType.VOWEL, "กุ", "ku", "ku", "Short vowel"),
    ThaiAlphabet("อู", "สระอู", "sara uu", "long 'oo'", AlphabetType.VOWEL, "กู", "koo", "koo", "Long vowel"),
    ThaiAlphabet("เอ", "สระเอ", "sara e", "short 'e'", AlphabetType.VOWEL, "เก", "ke", "ke", "Short vowel"),
    ThaiAlphabet("แอ", "สระแอ", "sara ae", "short 'ae'", AlphabetType.VOWEL, "แก", "kae", "kae", "Short vowel"),
    ThaiAlphabet("โอ", "สระโอ", "sara o", "long 'o'", AlphabetType.VOWEL, "โก", "ko", "ko", "Long vowel"),
    ThaiAlphabet("ออ", "สระออ", "sara or", "long 'or'", AlphabetType.VOWEL, "กอ", "kor", "kor", "Long vowel"),
    ThaiAlphabet("เอา", "สระเอา", "sara ao", "diphthong 'ao'", AlphabetType.VOWEL, "เกา", "kao", "kao", "Diphthong"),
    ThaiAlphabet("ไอ", "สระไอ", "sara ai", "diphthong 'ai'", AlphabetType.VOWEL, "ไก", "kai", "kai", "Diphthong"),
    ThaiAlphabet("ใอ", "สระใอ", "sara ai", "diphthong 'ai'", AlphabetType.VOWEL, "ใก", "kai", "kai", "Diphthong")
)

// Thai Tone Marks
val thaiToneMarks = listOf(
    ThaiAlphabet("่", "ไม้เอก", "mai ek", "low tone", AlphabetType.TONE_MARK, "ก่า", "ka (low)", "kà", "First tone mark"),
    ThaiAlphabet("้", "ไม้โท", "mai tho", "falling tone", AlphabetType.TONE_MARK, "ก้า", "ka (falling)", "kâ", "Second tone mark"),
    ThaiAlphabet("๊", "ไม้ตรี", "mai tri", "high tone", AlphabetType.TONE_MARK, "ก๊า", "ka (high)", "ká", "Third tone mark"),
    ThaiAlphabet("๋", "ไม้จัตวา", "mai chattawa", "rising tone", AlphabetType.TONE_MARK, "ก๋า", "ka (rising)", "kǎ", "Fourth tone mark")
)
