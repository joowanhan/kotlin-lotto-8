package lotto.controller

import camp.nextstep.edu.missionutils.Randoms
import lotto.model.Lotto
import lotto.view.InputView
import lotto.view.OutputView

class LottoController {
	
	fun run() {
		
		val amount = retry { InputView.readAmount() }
		val lottos = getLottos(amount)
		OutputView.printReceipt(lottos)
		
		val winLotto = Lotto(retry { InputView.readWinNumbers() })
		
		val bonusNumber = retry { InputView.readBonusNumber(winLotto.get()) }
		val winStats = Lotto.getStats(lottos, winLotto.get(), bonusNumber)
		val totalReturn = Lotto.getTotalReturn(winStats, amount)
		OutputView.printStats(winStats, totalReturn)
	}
	
	fun getLottos(amount: Int): List<Lotto> {
		val lottos = List(amount) {
			val numbers = Randoms.pickUniqueNumbersInRange(1, 45, 6).sorted()
			Lotto(numbers)
		}
		return lottos
	}
	
	// 우테코 맞춤형 재입력 처리 함수
	// <T>: 이 함수는 Int를 뱉을 수도, Lotto를 뱉을 수도 있으니 "T(Type)"라는 미지수를 쓴다. (Generic)
	// action: () -> T : "파라미터 없이 T를 반환하는 함수(함수명 action)"를 인자로 받겠다는 뜻이다.
	private fun <T> retry(action: () -> T): T {
		while (true) {
			try {
				return action()
			} catch (e: IllegalArgumentException) {
				// 실패하면 에러를 찍고 while문에 의해 다시 try로 돌아간다.
				// OutputView를 통해 에러를 출력하는 것이 더 좋다.
				OutputView.printError(e.message)
			}
		}
	}
	// 사용 예시
	// 1. 구입 금액 입력
	// 중괄호 { } 안에 "하고 싶은 행동"을 넣으면, retry 함수가 알아서 반복 실행해준다.
	// val amount = retry { inputView.readAmount() }
	
	// 2. 당첨 번호 입력
	// 여기서 T는 자동으로 Lotto 타입이 된다.
	// val winningLotto = retry { inputView.readWinningLotto() }
	
}