package com.luorentao.a202305100126.whattoeat

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.luorentao.a202305100126.whattoeat.widget.DecisionWheelView

class DecisionFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_decision, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val wheelView = view.findViewById<DecisionWheelView>(R.id.decision_wheel)
        val btnSpin = view.findViewById<Button>(R.id.btn_start_spin)
        val tvResult = view.findViewById<TextView>(R.id.tv_result)

        btnSpin.setOnClickListener {
            tvResult.text = "正在思考..."
            wheelView.startSpin()
            btnSpin.isEnabled = false // 防止重复点击
        }

        // 监听结果回调
        wheelView.onDecisionMade = { result ->
            tvResult.text = "决定就是：$result"
            Toast.makeText(context, "吃 $result!", Toast.LENGTH_SHORT).show()
            btnSpin.isEnabled = true
        }
    }
}
