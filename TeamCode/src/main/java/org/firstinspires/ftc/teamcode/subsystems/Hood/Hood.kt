package org.firstinspires.ftc.teamcode.subsystems.Hood

import androidx.core.math.MathUtils
import com.qualcomm.robotcore.hardware.HardwareMap
import com.qualcomm.robotcore.hardware.Servo
import com.seattlesolvers.solverslib.command.Command
import com.seattlesolvers.solverslib.command.InstantCommand
import com.seattlesolvers.solverslib.command.SubsystemBase

class Hood(hardwareMap: HardwareMap) : SubsystemBase() {
    private val servo: Servo

    init {
        servo = hardwareMap.get<Servo>(Servo::class.java, HoodConstants.Ids.hoodServoId)

        servo.direction = Servo.Direction.FORWARD
        setAngle(HoodConstants.Physics.minLimit)
    }

    fun setAngle(angle: Double) {
        val clampedAngle =
            MathUtils.clamp(angle, HoodConstants.Physics.minLimit, HoodConstants.Physics.maxLimit)
        servo.setPosition(clampedAngle)
    }

    fun setAngleCMD(angle: Double): Command {
        return InstantCommand({ setAngle(angle) })
    }

    val position: Double
        get() = servo.getPosition()
}
