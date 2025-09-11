console.log("contact.js");
const baseURL="http://localhost:8080";
// Get the modal element
const viewContactModal = document.getElementById('view_contact_modal');

// Define modal options
const options = {
    placement: 'bottom-right',
    backdrop: 'dynamic',
    backdropClasses: 'bg-gray-900/50 dark:bg-gray-900/80 fixed inset-0 z-40',
    closable: true,
    onHide: () => {
        console.log('modal is hidden');
    },
    onShow: () => {
        console.log('modal is shown');
    },
    onToggle: () => {
        console.log('modal has been toggled');
    },
};

// Modal instance options
const instanceOptions = {
    id: 'view_contact_modal',
    override: true
};

// Initialize the modal (assuming Flowbite)
const contactModal = new Modal(viewContactModal, options, instanceOptions);


function closeContactModal()
{
    contactModal.hide();
}

async function loadcontactdata(id)
{
    contactModal.show();
    console.log(id);
    try{
        const data = await (
            await fetch(`${baseURL}/api/contacts/${id}`)
        ).json();
        console.log(data);
        document.querySelector("#contact_name").innerHTML=data.name;
        document.querySelector('#modalPicture').innerHTML=data.picture;
        document.querySelector('#modalEmail').innerHTML=data.email;
        document.querySelector('#modalPhone').innerHTML=data.phonenumber;
    }
    catch (error){
            console.log("Error:",error);
    }
}

// // Initialize Delete Modal
// const deleteModalEl = document.getElementById('deleteModal');

// const deleteModal = new Modal(deleteModalEl, {
//     placement: 'center',
//     backdrop: 'dynamic',
//     backdropClasses: 'bg-black/40 backdrop-blur-sm fixed inset-0 z-40',
//     closable: true,
//     onHide: () => console.log('Delete modal hidden'),
//     onShow: () => console.log('Delete modal shown'),
//     onToggle: () => console.log('Delete modal toggled'),
// }, {
//     id: 'deleteModal',
//     override: true
// });

async function deletecontactdata(id){
 
    Swal.fire({
        title: "Are you sure?",
        text: "You won't be able to revert this!",
        icon: "warning",
        showCancelButton: true,
        confirmButtonColor: "#3085d6",
        cancelButtonColor: "#d33",
        confirmButtonText: "Yes, delete it!"
      }).then((result) => {
        if (result.isConfirmed) {
            const url = `${baseURL}/user/contacts/delete/`+ id;
            window.location.replace(url);
          Swal.fire({
            title: "Deleted!",
            text: "Your file has been deleted.",
            icon: "success"
          });
        }
      });
}


// function closeModal() {
//     deleteModal.hide();
// }


// function getCsrfToken() {
//     return document.querySelector('meta[name="_csrf"]').getAttribute('content');
// }
