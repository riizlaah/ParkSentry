using ParkSentryDesktop2.Forms;
using System;
using System.Collections.Generic;
using System.ComponentModel;
using System.Data;
using System.Drawing;
using System.Linq;
using System.Text;
using System.Threading.Tasks;
using System.Windows.Forms;

namespace ParkSentryDesktop2
{
    public partial class Login : Form
    {
        public Login()
        {
            InitializeComponent();
        }

        private void onTryLogin(object sender, EventArgs e)
        {
            if(username.Text.Length == 0)
            {
                MessageBox.Show("Username is required");
            }
            if (password.Text.Length == 0)
            {
                MessageBox.Show("Password is required");
            }
            var main = new Main(this);
            Hide();
            main.Show();
        }
    }
}
