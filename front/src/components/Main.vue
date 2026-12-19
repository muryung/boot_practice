<script setup>
    
</script>

<template>
    <main>
        <div class="title">글 목록</div>
        <div class="post-list">
            <div class="post">제목1</div>        
            <div class="post">제목2</div>        
            <div class="post">제목3</div>        
        </div>
        <button class="add-post-btn" type="submit">글 등록</button>
    </main>
</template>

<style lang="css" scoped>
    * {
        margin: 0;
        padding: 0;
        box-sizing: border-box;
    }

    .post-list {
        margin-top: 10px;
        display: flex;
        flex-direction: column;
        gap: 10px;
    }

    .post {
        display: flex;
        justify-content: left;
        align-items: center;
        width: 300px;
        height: 30px;
        border: 1px solid red;
        padding: 10px;
    }

    .add-post-btn {
        margin-top: 10px;
        padding: 2px 10px;
    }
    
</style>