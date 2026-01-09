package lotto.controller

import camp.nextstep.edu.missionutils.Randoms
import lotto.model.Lotto
import lotto.view.InputView
import lotto.view.OutputView

class LottoController {
	
	fun run() {
		OutputView.printBuy()
		val amount = InputView.readAmount()
		val lottosTemp = mutableListOf<Lotto>()
		repeat(amount) {
			lottosTemp.add(Lotto(Randoms.pickUniqueNumbersInRange(1, 45, 6).sorted()))
		}
		val lottos = lottosTemp.toList()
		OutputView.printReceipt(lottos)
		OutputView.printWinNumbersMessage()
		val winNumbers = InputView.readWinNumbers()
		OutputView.printBonusNumberMessage()
		val bonusNumber = InputView.readBonusNumber(winNumbers)
		val winStats = Lotto.getStats(lottos, winNumbers, bonusNumber)
		val totalReturn = Lotto.getTotalReturn(winStats, amount)
		OutputView.printStats(winStats, totalReturn)
	}
}