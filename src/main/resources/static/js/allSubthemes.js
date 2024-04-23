const deleteBuckets = document.querySelectorAll(".delete-flow-item");

deleteBuckets.forEach(bucket => {
    bucket.addEventListener("click", async() => {
        try{
            const flowId = bucket.getAttribute('flow-id');
            const projectId = bucket.getAttribute('project-id');

            const response = await fetch(`/api/${projectId}/flows/${flowId}`, {
                method:"DELETE"
            });


            if(response.status === 204){
                const flowItem = bucket.closest('.flow-item');
                flowItem.remove();
            }
        }catch (e) {
            console.error(e);
        }
    })
})