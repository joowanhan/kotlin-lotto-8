package lotto.view

import camp.nextstep.edu.missionutils.Console
import lotto.util.Constants.ERROR_MESSAGE_PREFIX
import lotto.util.Constants.INPUT_PURCHASE_AMOUNT
import lotto.util.Constants.LOTTO_PRICE
import kotlin.text.toInt
import kotlin.text.toIntOrNull

object InputView {
	
	fun readPurchaseAmount(): Int {
		println(INPUT_PURCHASE_AMOUNT)
		val input = Console.readLine()
		validatePurchaseAmount(input)
		println()
		return input.toInt()
	}
	
	private fun validatePurchaseAmount(input: String) {
		val amount = input.toIntOrNull()
		require(amount != null) { "$ERROR_MESSAGE_PREFIX 숫자를 입력해야 합니다." }
		require(amount > 0) { "$ERROR_MESSAGE_PREFIX 0보다 큰 금액을 입력해야 합니다." }
		require(amount % LOTTO_PRICE == 0) { "$ERROR_MESSAGE_PREFIX $LOTTO_PRICE 원 단위로 입력해야 합니다." }
	}
	
	
}