package lotto.view

import camp.nextstep.edu.missionutils.Console.*

object InputView {
	
	const val ERROR_PREFIX = "[ERROR]"
	const val BUY_MESSAGE = "구입금액을 입력해 주세요."
	const val WINNING_NUMBER_MESSAGE = "당첨 번호를 입력해 주세요."
	const val BONUS_NUMBER_MESSAGE = "보너스 번호를 입력해 주세요."
	
	fun readAmount(): Int {
		var amount: Int
		println(BUY_MESSAGE)
		val cost = readLine().toIntOrNull()
		when {
			cost == null -> throw IllegalArgumentException("구입금액은 숫자로만 이루어져야 합니다.")
			cost % 1000 != 0 -> throw IllegalArgumentException("구입금액은 1,000원으로 나누어 떨어져야 합니다.")
			else -> amount = cost / 1000
		}
		return amount
	}
	
	fun readWinNumbers(): List<Int> {
		println(WINNING_NUMBER_MESSAGE)
		
		val numbers = readLine().split(",")
			.map { it.toIntOrNull() ?: throw IllegalArgumentException("$ERROR_PREFIX: 잘못된 숫자 입력입니다.: $it ") }
		return numbers
		
	}
	
	fun readBonusNumber(winNumbers: List<Int>): Int {
		println(BONUS_NUMBER_MESSAGE)
		val number = readLine().toIntOrNull() ?: throw IllegalArgumentException("보너스 숫자는 정수여야 합니다.")
		if (winNumbers.contains(number)) {
			throw IllegalArgumentException("보너스 번호는 당첨번호와 중복 될 수 없습니다.")
		}
		return number
	}
	
}