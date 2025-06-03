package etf.ri.rma.newsfeedapp.dto

data class ImaggaResponse(
    val result: ImaggaResult
)

data class ImaggaResult(
    val tags: List<ImaggaTag>
)

data class ImaggaTag(
    val tag: TagName,
    val confidence: Double
)

data class TagName(val en: String)