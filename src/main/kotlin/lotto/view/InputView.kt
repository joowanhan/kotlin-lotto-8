package lotto.view
import camp.nextstep.edu.missionutils.Console.*
import kotlin.math.cos

object InputView {
	const val ERROR_PREFIX = "[ERROR]"
	fun readAmount(): Int {
		var valid = false
		var amount = 0
		
		while (!valid) {
			val cost = (readLine().toIntOrNull())
			try {
				  when {
					cost == null -> {
						throw IllegalArgumentException("구입금액은 숫자로만 이루어져야 합니다.")
					}
					cost % 1000 != 0 -> {
						throw IllegalArgumentException("구입금액은 1,000원으로 나누어 떨어져야 합니다.")
					}
					else -> {
						amount = cost / 1000
						valid = true
					}
				}
			}catch (e: IllegalArgumentException){
				println("$ERROR_PREFIX: ${e.message}: $cost")
				OutputView.printBuy()
			}
			
		}
		return amount
	}
	
}