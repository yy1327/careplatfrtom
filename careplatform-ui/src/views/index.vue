<template>
  <div class="index-container">
    <!-- 标题区域 - 通栏展示 -->
    <div id="title">
      校园活动发布报名平台
    </div>

    <!-- 简介区域 - 适度加宽，增加呼吸感 -->
    <div id="introduction">
      <div class="introduction-text">
        校园活动发布报名平台是针对学校学生进行活动报名的网站，用户可以通过该网站发布活动，并选择活动时间、地点、人数限制等，用户也可以通过该网站进行活动报名，并查看活动报名情况。
      </div>
    </div>

    <!-- 照片区域 - 宽幅网格，适配大屏 -->
    <div id="photo">
      <div class="photo-grid">
        <div class="grid-item" v-for="(item, index) in photoList" :key="index">
          <img :src="item.src" :alt="item.alt" @error="handleImgError($event, index)" loading="lazy" />
        </div>
      </div>
    </div>
  </div>
</template>

<script>
export default {
  name: 'IndexPage',
  data() {
    return {
      photoList: [
        { src: '/images/photo1.jpg', alt: '活动照片1' },
        { src: '/images/photo2.jpg', alt: '活动照片2' },
        { src: '/images/photo3.jpg', alt: '活动照片3' },
        { src: '/images/photo4.jpg', alt: '活动照片4' },
        { src: '/images/photo5.jpg', alt: '活动照片5' },
        { src: '/images/photo6.jpg', alt: '活动照片6' }
      ],
    }
  },
  methods: {
    handleImgError(e) {
      e.target.src = this.fallbackImg;
    }
  }
}
</script>

<style scoped lang="scss">
// 全局容器 - 通栏宽度，内边距适配
.index-container {
  width: 100%;
  min-height: 100vh;
  padding: 40px 20px;
  box-sizing: border-box;
  background-color: #f8f9fa; // 浅背景增加层次感
}

// 标题样式 - 通栏居中，加大字号和间距
#title {
  margin: 0 auto 40px; // 减少上下边距，增加底部间距
  font-weight: 600;
  color: #409eff;
  text-align: center;
  font-size: 42px; // 加大字号适配大屏
  letter-spacing: 2px; // 增加字间距更舒展
}

// 简介区域 - 加宽最大宽度，增加行高
#introduction {
  margin: 0 auto 50px; // 增加底部间距
  font-size: 20px;
  text-align: center;
  color: #333;

  .introduction-text {
    max-width: 900px; // 大幅加宽文本区域
    margin: 0 auto;
    line-height: 1.8; // 增加行高更易读
    padding: 0 20px;
  }
}

// 照片区域 - 宽幅网格，适配大屏
#photo {
  width: 100%;
  padding: 0; // 去掉多余内边距

  .photo-grid {
    display: grid;
    // 大屏4列，中屏2列，小屏1列 - 适配不同设备
    grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
    grid-gap: 20px; // 加大网格间距更舒展
    width: 100%;
    max-width: 1200px; // 大屏最大宽度，避免无限拉伸
    margin: 0 auto; // 居中

    .grid-item {
      aspect-ratio: 4/3; // 改为4:3的活动照片比例（更符合实景照片）
      overflow: hidden;
      border-radius: 12px; // 加大圆角更美观
      box-shadow: 0 4px 12px rgba(0, 0, 0, 0.08); // 柔和阴影
      transition: all 0.3s ease;

      // hover效果增强
      &:hover {
        transform: translateY(-5px); // 轻微上移
        box-shadow: 0 8px 20px rgba(0, 0, 0, 0.12);
      }

      img {
        width: 100%;
        height: 100%;
        object-fit: cover;
        transition: transform 0.5s ease;

        &:hover {
          transform: scale(1.08); // 适度放大
        }
      }
    }
  }
}

// 响应式适配 - 不同屏幕尺寸调整
@media (max-width: 1200px) {
  .photo-grid {
    max-width: 900px !important;
  }
}

@media (max-width: 768px) {
  #title {
    font-size: 32px;
  }

  #introduction .introduction-text {
    font-size: 18px;
    max-width: 600px;
  }

  .photo-grid {
    grid-gap: 15px !important;
    max-width: 600px !important;
  }
}

@media (max-width: 480px) {
  .index-container {
    padding: 20px 10px;
  }

  #title {
    font-size: 26px;
    margin-bottom: 20px;
  }

  .photo-grid {
    grid-template-columns: 1fr !important; // 移动端1列
    grid-gap: 10px !important;
  }
}
</style>
