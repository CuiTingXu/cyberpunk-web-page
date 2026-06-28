// 简单的页面切换 + 缓冲动画
const buttons = document.querySelectorAll('.nav button');
const pages = document.querySelectorAll('.page');
const buffer = document.getElementById('buffer');

buttons.forEach(btn=>{
  btn.addEventListener('click', e=>{
    if(btn.classList.contains('active')) return;
    const target = btn.dataset.target;
    // 激活缓冲层
    buffer.classList.add('show');
    // 0.28s 后切换页面，给出缓冲感（可调整）
    setTimeout(()=>{
      // 更新按钮状态
      buttons.forEach(b=>b.classList.remove('active'));
      btn.classList.add('active');
      // 切换页面
      pages.forEach(p=>{
        if(p.id===target){
          p.classList.add('active');
        }else{
          p.classList.remove('active');
        }
      });
      // 额外小延迟，制造平滑过渡
      setTimeout(()=>buffer.classList.remove('show'), 220);
    }, 280);
  });
});

// 点击缩略图可以切换到大图（示例交互）
document.querySelectorAll('.thumbs img').forEach(img=>{
  img.addEventListener('click', ()=>{
    // 显示缓冲并跳到画廊
    document.querySelector('.nav button[data-target="gallery"]').click();
    setTimeout(()=>{
      const big = document.querySelector('.big img');
      big.src = img.src;
    }, 360);
  });
});
