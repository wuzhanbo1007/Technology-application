<template>
    

        <div class="home">
            <div class="card" >
                <div class="container">

                    <div class="card-body">
                        <slot>
                            
                        </slot>  <!-- 这个标签表示把前边传过来的参数放到这里。-->
                    </div>

                </div>
            
            </div>
        </div>

</template>

<script>
export default{
    name:"ContentBase",
    components:{

    }
}
</script>

<style scoped>
.container{
    margin-top: 20px;
}


</style>