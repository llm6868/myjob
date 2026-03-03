// 消息工具类
import request from './request';

// 未读消息数量
export let unReadCount = 0;

// 加载未读消息数量
export const loadUnreadCount = async (receiverId, receiverType) => {
  try {
    // 从后端API获取未读消息数量
    const res = await request.get(`/messages/unreadCount?receiverId=${receiverId}&receiverType=${receiverType}`);
    if (res.code === '200') {
      unReadCount = res.data || 0;
    } else {
      console.error('获取未读消息数量失败:', res.msg);
      unReadCount = 0;
    }
  } catch (error) {
    console.error('获取未读消息数量失败:', error);
    unReadCount = 0;
  }
  return unReadCount;
};

// 获取未读消息数量
export const getUnreadCount = () => {
  return unReadCount;
};

// 重置未读消息数量
export const resetUnreadCount = () => {
  unReadCount = 0;
};
