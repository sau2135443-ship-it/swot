package swot

import java.io.File

fun isAcademic(email: String): Boolean {
    val parts = domainParts(email)
    return !isStoplisted(parts) && (isUnderTLD(parts) || findSchoolNames(parts).isNotEmpty())
}

fun findSchoolNames(emailOrDomain: String): List<String> {
    return findSchoolNames(domainParts(emailOrDomain))
}

fun isUnderTLD(parts: List<String>): Boolean {
    return checkReversed(Resources.tlds, parts)
}

fun isStoplisted(parts: List<String>): Boolean {
    return checkReversed(Resources.stoplist, parts)
}

private object Resources {
    val tlds = readReversedSet("/tlds.txt") ?: error("Cannot find /tlds.txt")
    val stoplist = readReversedSet("/stoplist.txt") ?: error("Cannot find /stoplist.txt")

    fun readList(resource: String) : Set<String>? {
        return File("lib/domains/$resource").takeIf { it.exists() }?.bufferedReader()?.lineSequence()?.toHashSet()
    }

    fun readReversedSet(resource: String) : Set<String>? {
        return File("lib/domains/$resource").takeIf { it.exists() }?.bufferedReader()?.useLines { lines ->
            lines.map { it.split('.').reversed().joinToString(".") }.toHashSet()
        }
    }
}

private fun checkReversed(set: Set<String>, parts: List<String>): Boolean {
    val sb = StringBuilder()
    for (part in parts) {
        if (sb.isNotEmpty()) {
            sb.append('.')
        }
        sb.append(part)
        if (set.contains(sb.toString())) return true
    }
    return false
}

private fun findSchoolNames(parts: List<String>): List<String> {
    val resourcePath = StringBuilder("")
    for (part in parts) {
        resourcePath.append('/').append(part)
        val school = Resources.readList("${resourcePath}.txt")
        if (school != null) {
            return school.toList()
        }
    }

    return arrayListOf()
}

private fun domainParts(emailOrDomain: String): List<String> {
    return emailOrDomain.trim().lowercase().substringAfter('@').substringAfter("://").substringBefore(':').split('.').reversed()
}

internal fun checkSet(set: Set<String>, parts: List<String>): Boolean {
    val subj = StringBuilder()
    for (part in parts) {
        subj.insert(0, part)
        if (set.contains(subj.toString())) return true
        subj.insert(0 ,'.')
    }
    return false
}
