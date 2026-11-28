package ro.pub.cs.diploma

import com.intellij.codeInspection.LocalQuickFix
import com.intellij.codeInspection.ProblemDescriptor
import com.intellij.openapi.project.Project
import com.intellij.psi.PsiMethod
import com.intellij.psi.PsiMethodCallExpression
import com.intellij.psi.PsiModifier
import com.siyeh.ig.BaseInspection
import com.siyeh.ig.BaseInspectionVisitor
import com.siyeh.ig.performance.TailRecursionInspection

/**
 * @see TailRecursionInspection
 */
class RemoveRecursionInspection : BaseInspection() {
    override fun getDisplayName(): String = RemoveRecursionBundle.message("remove.recursion.display.name")

    override fun buildErrorString(vararg infos: Any): String = RemoveRecursionBundle.message("remove.recursion.problem.descriptor")

    override fun buildFix(vararg infos: Any): LocalQuickFix? {
        val containingMethod = infos[0] as PsiMethod
        return if (!mayBeReplacedByIterativeMethod(containingMethod)) {
            null
        } else {
            object : LocalQuickFix {
                override fun getFamilyName(): String = RemoveRecursionBundle.message("remove.recursion.replace.quickfix")

                override fun applyFix(
                    project: Project,
                    descriptor: ProblemDescriptor,
                ) {
                    if (descriptor.psiElement?.isValid != true) {
                        return
                    }

                    val method = descriptor.psiElement.getContainingMethod() ?: return
                    createIterativeBody(4, method, NameManager(method)).take(9).toList()
                }
            }
        }
    }

    private fun mayBeReplacedByIterativeMethod(containingMethod: PsiMethod): Boolean {
        if (containingMethod.isVarArgs) {
            return false
        }
        val parameters = containingMethod.parameterList.parameters
        return parameters.none { it.hasModifierProperty(PsiModifier.FINAL) }
    }

    override fun buildVisitor(): BaseInspectionVisitor {
        return object : BaseInspectionVisitor() {
            override fun visitMethodCallExpression(expression: PsiMethodCallExpression) {
                super.visitMethodCallExpression(expression)
                val method = expression.getContainingMethod() ?: return
                if (expression.isRecursiveCallTo(method)) {
                    registerMethodCallError(expression, method)
                }
            }
        }
    }
}
