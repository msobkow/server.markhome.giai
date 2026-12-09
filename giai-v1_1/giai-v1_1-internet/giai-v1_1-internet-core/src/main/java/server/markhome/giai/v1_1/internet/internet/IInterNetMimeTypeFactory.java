
// Description: Java JPA Factory interface for MimeType.

/*
 *	com.tournamenthouse.mms.MovMemSys
 *
 *	Copyright (c) 2021-2027 Robert Pomedli rpomedli@tournamenthouse.com
 *	
 *	Tournamenthouse International Movement Memory System (MMS) 1.1
 *	
 *	This file and related directories are part of The Tournamenthouse International
 *	Movement Memory System, Version 1.1.
 *	
 *	This file and related directories consist of proprietary software copyright
 *	and owned by Robert Pomedli of Tournamenthouse.com headquartered in Orleans,
 *	Ontario, Canada, and produced in accordance with Canadian Legal requirements.
 *	
 *	All rights reserved. You may not possess, review, reference, or use this
 *	file or the subdirectories below unless authorized in writing by Robert Pomedli.
 *	
 *	Unless required by applicable law or agreed to in writing, software
 *	distributed under the License is distributed on an "AS IS" BASIS,
 *	WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied,
 *	unless required by the Canadian Legal System or international Treaties that
 *	Canada has signed on to.
 *	
 *	See the License for the specific language governing permissions and
 *	limitations under the License.
 *	
 *	This project incorporates and requires the giai-core 1.1 services from Mark
 *	Stephen Sobkow's projects:
 *	
 *		git clone git://github.com/msobkow/server.markhome.giai.giai-core.git
 *	
 *	Tournamenthouse International and Robert Pomedli are granted a Commercial Distribution
 *	License for giai-core by Mark Stephen Sobkow effective 2026-12-01T00:00:00Z as described
 *	by the sample license included with this project source, allowing them to distribute
 *	modified versions of the giai-core source code if they so require.
 *	
 */

package server.markhome.giai.v1_1.internet.internet;

import java.lang.reflect.*;
import java.net.*;
import java.rmi.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.internet.internetprotobj.*;

/*
 *	IInterNetMimeTypeFactory interface for MimeType
 */
public interface IInterNetMimeTypeFactory extends IInterNetProtMimeTypeFactory
{

	/**
	 *	Allocate a primary history key for MimeType instances.
	 *
	 *	@return	The new instance.
	 */
	IInterNetMimeTypeHPKey newHPKey();

	/**
	 *	Allocate a protected primary history key for MimeType instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetProtMimeTypeHPKey asProtected(IInterNetMimeTypeHPKey src);

	/**
	 *	Allocate a public primary history key for MimeType instances from a private instance.
	 *
	 *	@return	The new instance.
	 */
	IInterNetPubMimeTypeHPKey asPublic(IInterNetMimeTypeHPKey src);

	/**
	 *	Allocate a UNameIdx key over MimeType instances.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMimeTypeByUNameIdxKey newByUNameIdxKey();

	/**
	 *	Allocate a protected UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMimeTypeByUNameIdxKey asProtected(IInterNetMimeTypeByUNameIdxKey src);

	/**
	 *	Allocate a public UNameIdx key from a private instance.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMimeTypeByUNameIdxKey asPublic(IInterNetMimeTypeByUNameIdxKey src);

	/**
	 *	Allocate a MimeType interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMimeType newRec();

	/**
	 *	Allocate a protected MimeType interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMimeType asProtected(IInterNetMimeType src);

	/**
	 *	Allocate a public MimeType interface from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMimeType asPublic(IInterNetMimeType src);

	/**
	 *	Allocate a MimeType history interface implementation.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetMimeTypeH newHRec();

	/**
	 *	Allocate a protected MimeType history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetProtMimeTypeH asProtected(IInterNetMimeTypeH src);

	/**
	 *	Allocate a public MimeType history interface implementation from a private interface.
	 *
	 *	@return	The new instance.
	 */
	public IInterNetPubMimeTypeH asPublic(IInterNetMimeTypeH src);

}
