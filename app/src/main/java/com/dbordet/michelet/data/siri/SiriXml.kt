package com.dbordet.michelet.data.siri

import nl.adaptivity.xmlutil.XmlDeclMode
import nl.adaptivity.xmlutil.serialization.XML

/**
 * Format XML partagé par Retrofit (requête + réponse) et par les tests unitaires.
 */
val siriXml: XML = XML.recommended_1_0 {
    // Ajoute <?xml version="1.0" encoding="UTF-8"?> en tête de la requête
    xmlDeclMode = XmlDeclMode.Charset
    // La réponse SIRI contient beaucoup plus de champs que nos DTO : on ignore le reste
    // (équivalent XML de `Json { ignoreUnknownKeys = true }`).
    policy {
        ignoreUnknownChildren()
    }
}
