// ページロード時の処理
document.addEventListener('DOMContentLoaded', function() {
    // templateファイルからの値受け取り
    const scriptId = "detailScript";
    const scriptElement = document.getElementById(scriptId);
    const partsName = scriptElement.dataset.partsName;
    const partsNumber = scriptElement.dataset.partsNumber;

    // 削除確認ダイアログ
    const deleteForms = document.querySelectorAll('.delete-form');
    deleteForms.forEach(form => {
        form.addEventListener('submit', function(e){
            e.preventDefault();
            const message = `本当にこの部品を削除しますか？\n\n` +
                        `部品名: ` + partsName + `\n` +
                        `部品番号:` + partsNumber + `\n\n` +
                        `削除した部品は復元できません。`;
            
            // OKを押した場合のみ送信
            if(confirm(message)){
                form.submit();
            };
        });
    })


    // スムーズスクロール
    const buttons = document.querySelectorAll('a[href^="#"]');
    buttons.forEach(button => {
        button.addEventListener('click', function(e) {
            e.preventDefault();
            const targetId = this.getAttribute('href').substring(1);
            const targetElement = document.getElementById(targetId);
            if (targetElement) {
                targetElement.scrollIntoView({ behavior: 'smooth' });
            }
        });
    });
});