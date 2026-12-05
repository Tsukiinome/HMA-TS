package icu.nullptr.hidemyapplist.util

import androidx.core.net.toUri
import icu.nullptr.hidemyapplist.MyApp.Companion.hmaApp

/**
 * Links to the HMA-TS documentation pages that live in the `docs` folder of the repository.
 * The anchors are defined explicitly in the pages, so they are the same in every language.
 */
object WikiUtils {
    private const val DOCS_URL = "https://github.com/Tsukiinome/HMA-TS/blob/master/docs"

    private const val WIKI_MAIN_PAGE = 0
    private const val WIKI_FILTER_CATEGORIES = 1
    private const val WIKI_BULK_CONFIG_WIZARD = 2

    val mainPageURL get() = getLink(WIKI_MAIN_PAGE).toUri()
    val filterCategoriesURL get() = getLink(WIKI_FILTER_CATEGORIES).toUri()
    val bulkConfigWizardURL get() = getLink(WIKI_BULK_CONFIG_WIZARD).toUri()

    private fun pageLinks(fileName: String) = mapOf(
        WIKI_MAIN_PAGE to "$DOCS_URL/$fileName",
        WIKI_FILTER_CATEGORIES to "$DOCS_URL/$fileName#filter-logs-categories",
        WIKI_BULK_CONFIG_WIZARD to "$DOCS_URL/$fileName#bulk-config-wizard",
    )

    // Languages without their own page fall back to English
    private val wikiUrls = mapOf(
        "en" to pageLinks("About-HMA-TS.md"),
        "es" to pageLinks("About-HMA-TS.es.md"),
    )

    @Suppress("DEPRECATION")
    private val linksForLanguage get(): Map<Int, String> {
        val locale = hmaApp.resources.configuration.locale
        return wikiUrls[locale.language.lowercase()] ?: wikiUrls["en"]!!
    }

    private fun getLink(purpose: Int) = linksForLanguage[purpose] ?: linksForLanguage[WIKI_MAIN_PAGE]!!
}
