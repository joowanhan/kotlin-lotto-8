package lotto.view



object OutputView {
	


	fun printError(message: String?) {
		println(message ?: "[ERROR] 알 수 없는 오류가 발생했습니다.")
	}
}