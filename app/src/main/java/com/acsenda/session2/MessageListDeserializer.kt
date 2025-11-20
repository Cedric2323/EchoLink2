package com.acsenda.session2

import com.google.gson.*
import java.lang.reflect.Type
import com.google.gson.reflect.TypeToken

class MessageListDeserializer : JsonDeserializer<List<Message>> {
    override fun deserialize(
        json: JsonElement?,
        typeOfT: Type?,
        context: JsonDeserializationContext?
    ): List<Message> {
        val bodyString = json?.asString ?: return emptyList()
        if (bodyString.isEmpty()) {
            return emptyList()
        }

        // Assuming the body is a string of concatenated JSON objects
        // Let's make it a valid JSON array string
        val correctedJson = "[" + bodyString.replace("}{", "},{") + "]"

        // Now, parse the corrected JSON string
        val gson = Gson()
        val messageListType = object : TypeToken<List<Message>>() {}.type
        return gson.fromJson(correctedJson, messageListType)
    }
}