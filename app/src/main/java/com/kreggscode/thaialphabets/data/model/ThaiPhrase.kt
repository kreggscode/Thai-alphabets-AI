package com.kreggscode.thaialphabets.data.model

data class ThaiPhrase(
    val thai: String,
    val english: String,
    val romanization: String,
    val category: PhraseCategory
)

enum class PhraseCategory {
    GREETINGS,
    BASIC,
    FOOD,
    TRAVEL,
    SHOPPING,
    EMERGENCY,
    NUMBERS
}

val thaiPhrases = listOf(
    // Greetings
    ThaiPhrase("สวัสดี", "Hello/Goodbye", "sawatdee", PhraseCategory.GREETINGS),
    ThaiPhrase("สวัสดีครับ", "Hello (male)", "sawatdee khrap", PhraseCategory.GREETINGS),
    ThaiPhrase("สวัสดีค่ะ", "Hello (female)", "sawatdee kha", PhraseCategory.GREETINGS),
    ThaiPhrase("ขอบคุณ", "Thank you", "khop khun", PhraseCategory.GREETINGS),
    ThaiPhrase("ขอโทษ", "Sorry/Excuse me", "khor thot", PhraseCategory.GREETINGS),
    ThaiPhrase("ไม่เป็นไร", "It's okay/You're welcome", "mai pen rai", PhraseCategory.GREETINGS),
    
    // Basic
    ThaiPhrase("ใช่", "Yes", "chai", PhraseCategory.BASIC),
    ThaiPhrase("ไม่ใช่", "No", "mai chai", PhraseCategory.BASIC),
    ThaiPhrase("คุณชื่ออะไร", "What is your name?", "khun chue arai", PhraseCategory.BASIC),
    ThaiPhrase("ฉันชื่อ...", "My name is...", "chan chue...", PhraseCategory.BASIC),
    ThaiPhrase("คุณสบายดีไหม", "How are you?", "khun sabai dee mai", PhraseCategory.BASIC),
    ThaiPhrase("สบายดี", "I'm fine", "sabai dee", PhraseCategory.BASIC),
    ThaiPhrase("ยินดีที่ได้รู้จัก", "Nice to meet you", "yin dee tee dai roo jak", PhraseCategory.BASIC),
    
    // Food
    ThaiPhrase("อร่อย", "Delicious", "aroi", PhraseCategory.FOOD),
    ThaiPhrase("ผมหิว", "I'm hungry (male)", "phom hiu", PhraseCategory.FOOD),
    ThaiPhrase("ดิฉันหิว", "I'm hungry (female)", "dichan hiu", PhraseCategory.FOOD),
    ThaiPhrase("น้ำ", "Water", "nam", PhraseCategory.FOOD),
    ThaiPhrase("ข้าว", "Rice", "khao", PhraseCategory.FOOD),
    ThaiPhrase("ผัดไทย", "Pad Thai", "phat thai", PhraseCategory.FOOD),
    ThaiPhrase("ต้มยำกุ้ง", "Tom Yum Goong", "tom yam kung", PhraseCategory.FOOD),
    ThaiPhrase("เช็คบิล", "Check please", "check bin", PhraseCategory.FOOD),
    
    // Travel
    ThaiPhrase("ห้องน้ำอยู่ที่ไหน", "Where is the bathroom?", "hong nam yoo tee nai", PhraseCategory.TRAVEL),
    ThaiPhrase("นี่ที่ไหน", "Where is this?", "nee tee nai", PhraseCategory.TRAVEL),
    ThaiPhrase("ไปไหน", "Where are you going?", "pai nai", PhraseCategory.TRAVEL),
    ThaiPhrase("ตรงไป", "Go straight", "trong pai", PhraseCategory.TRAVEL),
    ThaiPhrase("เลี้ยวซ้าย", "Turn left", "liao sai", PhraseCategory.TRAVEL),
    ThaiPhrase("เลี้ยวขวา", "Turn right", "liao khwa", PhraseCategory.TRAVEL),
    ThaiPhrase("ใกล้ไหม", "Is it close?", "glai mai", PhraseCategory.TRAVEL),
    ThaiPhrase("ไกลไหม", "Is it far?", "glai mai", PhraseCategory.TRAVEL),
    
    // Shopping
    ThaiPhrase("เท่าไหร่", "How much?", "thao rai", PhraseCategory.SHOPPING),
    ThaiPhrase("แพงไป", "Too expensive", "phaeng pai", PhraseCategory.SHOPPING),
    ThaiPhrase("ลดได้ไหม", "Can you discount?", "lot dai mai", PhraseCategory.SHOPPING),
    ThaiPhrase("ซื้อ", "Buy", "sue", PhraseCategory.SHOPPING),
    ThaiPhrase("ขาย", "Sell", "khai", PhraseCategory.SHOPPING),
    
    // Emergency
    ThaiPhrase("ช่วยด้วย", "Help!", "chuay duay", PhraseCategory.EMERGENCY),
    ThaiPhrase("ตำรวจ", "Police", "tamruat", PhraseCategory.EMERGENCY),
    ThaiPhrase("โรงพยาบาล", "Hospital", "rong phayaban", PhraseCategory.EMERGENCY),
    ThaiPhrase("หมอ", "Doctor", "mor", PhraseCategory.EMERGENCY),
    ThaiPhrase("ฉันป่วย", "I'm sick", "chan puay", PhraseCategory.EMERGENCY),
    
    // Numbers
    ThaiPhrase("หนึ่ง", "One", "neung", PhraseCategory.NUMBERS),
    ThaiPhrase("สอง", "Two", "song", PhraseCategory.NUMBERS),
    ThaiPhrase("สาม", "Three", "sam", PhraseCategory.NUMBERS),
    ThaiPhrase("สี่", "Four", "see", PhraseCategory.NUMBERS),
    ThaiPhrase("ห้า", "Five", "ha", PhraseCategory.NUMBERS),
    ThaiPhrase("หก", "Six", "hok", PhraseCategory.NUMBERS),
    ThaiPhrase("เจ็ด", "Seven", "jet", PhraseCategory.NUMBERS),
    ThaiPhrase("แปด", "Eight", "paet", PhraseCategory.NUMBERS),
    ThaiPhrase("เก้า", "Nine", "kao", PhraseCategory.NUMBERS),
    ThaiPhrase("สิบ", "Ten", "sip", PhraseCategory.NUMBERS)
)
