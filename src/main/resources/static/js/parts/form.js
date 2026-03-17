 document.addEventListener('DOMContentLoaded', function() {
    // Booleanの定数(dataの受け渡しではString型になるためScriptで判定)
    const trueStr = "true";
    const falseStr = "false";

    // 画面からの値受け取り
    const scriptElement = document.getElementById("formScript");
    const isEditStr = scriptElement.dataset.isEdit ?? falseStr;

    // 価格入力フォーマット
    const priceInput = document.getElementById('price');
    if (priceInput) {
        priceInput.addEventListener('input', function() {
            // 負の値を防ぐ
            if (this.value < 0) {
                this.value = 0;
            }
        });
    }
    
    // フォーム送信時の確認（編集時のみ）
    const form = document.querySelector('.card-body').querySelector('form');
    const isEdit = isEditStr.trim().toLowerCase() === "true";
    if (form && isEdit) {
        form.addEventListener('submit', function(e) {
            e.preventDefault();
            if (confirm('部品情報を更新しますか？')) {
                form.submit();
            }
        });
    }
    
    // 入力値の自動トリミング
    const textInputs = document.querySelectorAll('input[type="text"], textarea');
    textInputs.forEach(input => {
        input.addEventListener('blur', function() {
            this.value = this.value.trim();
        });
    });
});