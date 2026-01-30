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
    return isUnderTLD(parts.reversed().joinToString("."))
}

fun isUnderTLD(domain: String): Boolean {
    return checkSet(Resources.tlds, domain)
}

fun isStoplisted(parts: List<String>): Boolean {
    return isStoplisted(parts.reversed().joinToString("."))
}

fun isStoplisted(domain: String): Boolean {
    return checkSet(Resources.stoplist, domain)
}

private object Resources {
    val tlds = readList("/tlds.txt") ?: error("Cannot find /tlds.txt")
    val stoplist = readList("/stoplist.txt") ?: error("Cannot find /stoplist.txt")

    fun readList(resource: String) : Set<String>? {
        return File("lib/domains/$resource").takeIf { it.exists() }?.bufferedReader()?.lineSequence()?.toHashSet()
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

internal fun checkSet(set: Set<String>, domain: String): Boolean {
    var idx = domain.lastIndexOf('.')
    while (idx >= 0) {
        val suffix = domain.substring(idx + 1)
        if (set.contains(suffix)) return true
        idx = domain.lastIndexOf('.', idx - 1)
    }
    if (set.contains(domain)) return true
    return false
}
