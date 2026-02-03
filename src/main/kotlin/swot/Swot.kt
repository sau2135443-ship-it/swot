package swot

import java.io.File

fun isAcademic(email: String): Boolean {
    val domain = getDomain(email)
    if (isStoplisted(domain)) return false
    if (isUnderTLD(domain)) return true

    val parts = domain.split('.').reversed()
    return findSchoolNames(parts).isNotEmpty()
}

fun findSchoolNames(emailOrDomain: String): List<String> {
    return findSchoolNames(domainParts(emailOrDomain))
}

fun isUnderTLD(parts: List<String>): Boolean {
    return checkReversed(Resources.tlds, parts)
}

fun isUnderTLD(domain: String): Boolean {
    return checkReversed(Resources.tlds, domain)
}

fun isStoplisted(parts: List<String>): Boolean {
    return checkReversed(Resources.stoplist, parts)
}

fun isStoplisted(domain: String): Boolean {
    return checkReversed(Resources.stoplist, domain)
}

private object Resources {
    val tlds = readReversedList("/tlds.txt") ?: error("Cannot find /tlds.txt")
    val stoplist = readReversedList("/stoplist.txt") ?: error("Cannot find /stoplist.txt")

    fun readList(resource: String) : Set<String>? {
        return File("lib/domains/$resource").takeIf { it.exists() }?.bufferedReader()?.lineSequence()?.toHashSet()
    }

    fun readReversedList(resource: String) : Set<String>? {
        return File("lib/domains/$resource").takeIf { it.exists() }?.bufferedReader()?.lineSequence()?.map { it.reversed() }?.toHashSet()
    }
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

private fun getDomain(emailOrDomain: String): String {
    return emailOrDomain.trim().lowercase().substringAfter('@').substringAfter("://").substringBefore(':')
}

private fun domainParts(emailOrDomain: String): List<String> {
    return getDomain(emailOrDomain).split('.').reversed()
}

internal fun checkReversed(set: Set<String>, domain: String): Boolean {
    val sb = StringBuilder()
    for (i in domain.indices.reversed()) {
        sb.append(domain[i])
        if (i == 0 || domain[i - 1] == '.') {
            if (set.contains(sb.toString())) return true
        }
    }
    return false
}

internal fun checkReversed(set: Set<String>, parts: List<String>): Boolean {
    val sb = StringBuilder()
    for (i in parts.indices) {
        val part = parts[i]
        for (j in part.indices.reversed()) {
            sb.append(part[j])
        }
        if (set.contains(sb.toString())) return true

        if (i < parts.size - 1) {
            sb.append('.')
        }
    }
    return false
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
