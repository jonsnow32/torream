package cloud.streamless.torream.ads.providers

/** Used by builds made with `-PnoAds`, which do not include any ad SDK. */
fun networkAdProviders(): List<AdProvider> = emptyList()
