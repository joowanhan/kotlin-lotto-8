package lotto.view

import lotto.model.Lotto
import lotto.util.Constants.PURCHASE_COUNT_MESSAGE
import kotlin.collections.forEach

object OutputView {
	fun printPurchasedLottos(lottos: List<Lotto>) {
		println(PURCHASE_COUNT_MESSAGE.format(lottos.size))
		lottos.forEach {
			println(it.getSortedNumbers())
		}
		println() // 개행
	}
	


	fun printError(message: String?) {
		println(message ?: "[ERROR] 알 수 없는 오류가 발생했습니다.")
	}
}