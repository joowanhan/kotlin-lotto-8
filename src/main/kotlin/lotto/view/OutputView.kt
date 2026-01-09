package lotto.view

import lotto.enums.Wins
import lotto.model.Lotto
import java.util.SortedMap

object OutputView {
	
	const val BUY_MESSAGE = "구입금액을 입력해 주세요."
	const val WINNING_NUMBER_MESSAGE = "당첨 번호를 입력해 주세요."
	const val BONUS_NUMBER_MESSAGE = "보너스 번호를 입력해 주세요."
	const val STAT_PREFIX = "당첨 통계\n---"
	fun printBuy() {
		println(BUY_MESSAGE)
	}
	
	fun printReceipt(lottos: List<Lotto>) {
		println("${lottos.size}개를 구매했습니다. ")
		lottos.forEach { lotto ->
			println(lotto.get())
		}
	}
	
	fun printWinNumbersMessage() {
		println(WINNING_NUMBER_MESSAGE)
	}
	
	fun printBonusNumberMessage() {
		println(BONUS_NUMBER_MESSAGE)
		
	}
	
	fun printStats(winStats: SortedMap<Wins, Int>, totalReturn: Double) {
		println(STAT_PREFIX)
		winStats.forEach { (key, value) ->
			if (key == Wins.SECOND) {
				println("${key.count}개 일치, 보너스 볼 일치 (${String.format("%,d", key.prize)}원) - ${value}개")
			}
			println("${key.count}개 일치 (${String.format("%,d", key.prize)}원) - ${value}개")
			
		}
		println("총 수익률은 ${totalReturn}%입니다.")
		
	}
	
}