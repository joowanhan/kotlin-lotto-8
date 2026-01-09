package lotto.view

import lotto.model.Lotto

object OutputView {
	
	const val BUY_MESSAGE = "구입금액을 입력해 주세요."
	const val WINNING_NUMBER_MESSAGE = "당첨 번호를 입력해 주세요."
	const val BONUS_NUMBER_MESSAGE = "보너스 번호를 입력해 주세요."
	fun printBuy(){
		println(BUY_MESSAGE)
	}
	
	fun printReceipt(lottos: List<Lotto>){
		println("${lottos.size}개를 구매했습니다. ")
		lottos.forEach { lotto ->
			println(lotto.get())
		}
	}
	
	fun printWinNumbersMessage(){
		println(WINNING_NUMBER_MESSAGE)
	}
	
	fun printBonusNumberMessage(){
		println(BONUS_NUMBER_MESSAGE)
	
	}
	
	
	

}