// Description: Java 25 Table Object implementation for URLProtocol.

/*
 *	server.markhome.giai.BusModel
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow
 *	
 *	server.markhome.giai.busmodel - Guided Intelligence Architecture Implementation v1.1.42 BusModel - Business Model
 *	
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mark.sobkow@gmail.com)
 *	
 *	Licensed under the GNU General Public License, Version 3.0 or later with classpath exception, or under a Commercial License
 *	purchased from Mark Stephen Sobkow by contacting him at mark.sobkow@gmail.com and negotiating terms to cover your legal
 *	requirements for your product and tool development plans, arrange payment using Canadian legal currency transfer facilities,
 *	and receive your customized Commercial License granting permission to extend and enhance the GNU GPL 3.0 or later licensed
 *	code base that comprises the Guided Intelligence Business Model definition and implementation.
 *	
 *	In the event that you purchase a Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate
 *	International or Canadian Legal Restrictions on Software Development and Deployment.
 *	
 *	In the event that you purchase a Commercial Distribution License, your License will be terminated if your oganization is rebranded, merged, or restructured.
 *	
 *	In the event that you purchase a Transferrable Commercial License, your License is only terminated if your organization develops or produces illegal software
 *	tools and technologies according to International Treaty Law, or Laws of the Country of Canada, in accordance with the legal restrictions on Canadian Application
 *	Source Code Development, Deployment, and Distribution.
 *	
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the
 *	License or Commercial License applicable to the source code files in question.
 *	
 *	Samples of the Commercial License permission grants are available at the following URL.  You should also have received samples of the commercial licenses with
 *	this module of application code or configuration and driver data.
 *	
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *		file:sample-giai-v1_1-ethical-development-license.txt
 *		file:sample-giai-v1_1-ethical-deployment-license.txt
 *		file:sample-giai-v1_1-ethical-distribution-license.txt
 *		file:sample-giai-v1_1-transferrable-ethical-license.txt
 *	
 *	but do not actually grant any permissions to your organization as they have not yet been negotiated for, paid for, or delivered to your organization; they are
 *	only examples of what permissions the Commercial Licenses grant.
 *	
 *	You may obtain a copy of the General Public License at:
 *	
 *		http://gnu.org/
 *	
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *	
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow
 *	for a commercial license at mark.sobkow@gmail.com.
 *	
 *	SPDX-License-Identifier: GPL-3.0-or-later
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-development-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-deployment-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-ethical-distribution-license
 *	SPDX-License-Identifier: LicenseRef-sample-giai-v1_1-transferrable-ethical-license
 */

package server.markhome.giai.v1_1.internet.internetobj;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.time.*;
import java.util.*;
import org.apache.commons.codec.binaryCFCore64;
import org.apache.commons.text.StringEscapeUtils;
import server.markhome.cf.*;
import server.markhome.cf.dbutil.*;

import server.markhome.giai.v1_1.secure.securepub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetpub.*;
import server.markhome.giai.v1_1.internet.internetprot.*;
import server.markhome.giai.v1_1.internet.internet.*;
import server.markhome.giai.v1_1.secure.securepubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetpubobj.*;
import server.markhome.giai.v1_1.internet.internetprotobj.*;

public class InterNetURLProtocolTableObj
	implements IInterNetURLProtocolTableObj
{
	protected IBusModelSchemaObj schema;
	protected static int runtimeClassCode = IInterNetURLProtocol.CLASS_CODE;
	protected static final int backingClassCode = IInterNetURLProtocol.CLASS_CODE;
	private Map<$implCommaIJavaOptAtomType$, IInterNetURLProtocolObj> members;
	private Map<$implCommaIJavaOptAtomType$, IInterNetURLProtocolObj> allURLProtocol;
	private Map< IInterNetURLProtocolByUNameIdxKey,
		IInterNetURLProtocolObj > indexByUNameIdx;
	private Map< IInterNetURLProtocolByIsSecureIdxKey,
		Map<$implCommaIJavaOptAtomType$, IInterNetURLProtocolObj > > indexByIsSecureIdx;
	public static String TABLE_NAME = "URLProtocol";
	public static String TABLE_DBNAME = "urlproto";

	public InterNetURLProtocolTableObj() {
		schema = null;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetURLProtocolObj>();
		allURLProtocol = null;
		indexByUNameIdx = null;
		indexByIsSecureIdx = null;
	}

	public InterNetURLProtocolTableObj( IInterNetSchemaObj argSchema ) {
		schema = (IBusModelSchemaObj)argSchema;
		members = new HashMap<$implCommaIJavaOptAtomType$, IInterNetURLProtocolObj>();
		allURLProtocol = null;
		indexByUNameIdx = null;
		indexByIsSecureIdx = null;
	}
	
	/**
	 *	Get class code always returns the runtime class code for the objects, which is not stable until the application is done initializing and registering its objects.
	 *
	 *	@return runtime classcode
	 */ 
	@Override
	public int getClassCode() {
		return InterNetURLProtocolTableObj.getRuntimeClassCode();
	}	

	/**
	 *	Get the backing store schema's class code, which is hard-coded into the object hierarchy.
	 *
	 *	@return The hardcoded backing store class code for this object, which is only valid in that schema.
	 */
	public static int getBackingClassCode() {
		return( backingClassCode );
	}

	/**
	 *	Get the runtime class code for this table; this value is only stable after the application is fully initialized.
	 *
	 *	@return runtimeClassCode
	 */
	public static int getRuntimeClassCode() {
		return( runtimeClassCode );
	}

	/**
	 *	Set the runtime class code for this table; this is done only during application initialization by the SchemaObj's <tt>initClassCodes()</tt> static method,
	 *	which will only set the class codes once and never again.  Once set, the class codes are immutable within the application.
	 *	Application programmers should never invoke this method, so it has package access only.
	 *
	 *	@param	argNewClassCode	The runtime class code to be used by clients and integrated application logic to identify this table of this schema.
	 */
	static void setRuntimeClassCode(int argNewClassCode ) {
		if (argNewClassCode <= 0) {
			throw new CFArgumentUnderflowException(InterNetURLProtocolTableObj.class, "setRuntimeClassCode", 1, "argNewClassCode", argNewClassCode, 1);
		}
		runtimeClassCode = argNewClassCode;
	}

	@Override
	public IInterNetSchemaObj getSchema() {
		return( schema );
	}

	@Override
	public void setSchema( IInterNetSchemaObj value ) {
		schema = (IBusModelSchemaObj)value;
	}

	@Override
	public String getTableName() {
		return( TABLE_NAME );
	}

	@Override
	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	@Override
	public Class getObjQualifyingClass() {
		return( null );
	}


	@Override
	public void minimizeMemory() {
		allURLProtocol = null;
		indexByUNameIdx = null;
		indexByIsSecureIdx = null;
		List<IInterNetURLProtocolObj> toForget = new LinkedList<IInterNetURLProtocolObj>();
		IInterNetURLProtocolObj cur = null;
		Iterator<IInterNetURLProtocolObj> iter = members.values().iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			toForget.add( cur );
		}
		iter = toForget.iterator();
		while( iter.hasNext() ) {
			cur = iter.next();
			cur.forget();
		}
	}
	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	InterNetURLProtocolObj.
	 */
	@Override
	public IInterNetURLProtocolObj newInstance() {
		IInterNetURLProtocolObj inst = new InterNetURLProtocolObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	InterNetURLProtocolObj.
	 */
	@Override
	public IInterNetURLProtocolEditObj newEditInstance( IInterNetURLProtocolObj orig ) {
		IInterNetURLProtocolEditObj edit = new InterNetURLProtocolEditObj( orig );
		return( edit );
	}

	@Override
	public IInterNetURLProtocolObj constructByClassCode( int backingClassCode ) {
		IInterNetURLProtocolObj obj = null;
		if( backingClassCode == IInterNetURLProtocol.CLASS_CODE) {
			obj = ((IInterNetSchemaObj)schema).getURLProtocolTableObj().newInstance();
		}
		return( obj );
	}

	@Override
	public IInterNetURLProtocolObj realiseURLProtocol( IInterNetURLProtocolObj Obj ) {
		IInterNetURLProtocolObj obj = Obj;
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetURLProtocolObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			IInterNetURLProtocolObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByUNameIdx != null ) {
				IInterNetURLProtocolByUNameIdxKey keyUNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryURLProtocol().newByUNameIdxKey();
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.remove( keyUNameIdx );
			}

			if( indexByIsSecureIdx != null ) {
				IInterNetURLProtocolByIsSecureIdxKey keyIsSecureIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryURLProtocol().newByIsSecureIdxKey();
				keyIsSecureIdx.setRequiredIsSecure( keepObj.getRequiredIsSecure() );
				Map<$implCommaIJavaOptAtomType$, IInterNetURLProtocolObj > mapIsSecureIdx = indexByIsSecureIdx.get( keyIsSecureIdx );
				if( mapIsSecureIdx != null ) {
					mapIsSecureIdx.remove( keepObj.getPKey() );
					if( mapIsSecureIdx.size() <= 0 ) {
						indexByIsSecureIdx.remove( keyIsSecureIdx );
					}
				}
			}

			keepObj.setRec( Obj.getRec() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByUNameIdx != null ) {
				IInterNetURLProtocolByUNameIdxKey keyUNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryURLProtocol().newByUNameIdxKey();
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( indexByIsSecureIdx != null ) {
				IInterNetURLProtocolByIsSecureIdxKey keyIsSecureIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryURLProtocol().newByIsSecureIdxKey();
				keyIsSecureIdx.setRequiredIsSecure( keepObj.getRequiredIsSecure() );
				Map<$implCommaIJavaOptAtomType$, IInterNetURLProtocolObj > mapIsSecureIdx = indexByIsSecureIdx.get( keyIsSecureIdx );
				if( mapIsSecureIdx != null ) {
					mapIsSecureIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( allURLProtocol != null ) {
				allURLProtocol.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allURLProtocol != null ) {
				allURLProtocol.put( keepObj.getPKey(), keepObj );
			}

			if( indexByUNameIdx != null ) {
				IInterNetURLProtocolByUNameIdxKey keyUNameIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryURLProtocol().newByUNameIdxKey();
				keyUNameIdx.setRequiredName( keepObj.getRequiredName() );
				indexByUNameIdx.put( keyUNameIdx, keepObj );
			}

			if( indexByIsSecureIdx != null ) {
				IInterNetURLProtocolByIsSecureIdxKey keyIsSecureIdx =
					schema.getInterNetBackingStore().getInterNetFactory().getFactoryURLProtocol().newByIsSecureIdxKey();
				keyIsSecureIdx.setRequiredIsSecure( keepObj.getRequiredIsSecure() );
				Map<$implCommaIJavaOptAtomType$, IInterNetURLProtocolObj > mapIsSecureIdx = indexByIsSecureIdx.get( keyIsSecureIdx );
				if( mapIsSecureIdx != null ) {
					mapIsSecureIdx.put( keepObj.getPKey(), keepObj );
				}
			}

		}
		return( keepObj );
	}

	@Override
	public IInterNetURLProtocolObj createURLProtocol( IInterNetURLProtocolObj Obj ) {
		IInterNetURLProtocolObj obj = Obj;
		IInterNetURLProtocol rec = obj.getURLProtocolRec();
		schema.getInterNetBackingStore().getTableURLProtocol().createURLProtocol(
			null,
			rec );
		obj.copyRecToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public IInterNetURLProtocolObj readURLProtocol( $implCommaIJavaOptAtomType$ pkey ) {
		return( readURLProtocol( pkey, false ) );
	}

	@Override
	public IInterNetURLProtocolObj readURLProtocol( $implCommaIJavaOptAtomType$ pkey, boolean forceRead ) {
		IInterNetURLProtocolObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			IInterNetURLProtocol readRec = schema.getInterNetBackingStore().getTableURLProtocol().readDerivedByIdIdx( null,
						pkey );
			if( readRec != null ) {
				obj = schema.getURLProtocolTableObj().newInstance();
				obj.setPKey( readRec.getPKey() );
				obj.setRec( readRec );
				obj = (IInterNetURLProtocolObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public IInterNetURLProtocolObj readCachedURLProtocol( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetURLProtocolObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	@Override
	public void reallyDeepDisposeURLProtocol( IInterNetURLProtocolObj obj )
	{
		final String S_ProcName = "InterNetURLProtocolTableObj.reallyDeepDisposeURLProtocol() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		$implCommaIJavaOptAtomType$ pkey = obj.getPKey();
		IInterNetURLProtocolObj existing = readCachedURLProtocol( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		IInterNetURLProtocolByUNameIdxKey keyUNameIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryURLProtocol().newByUNameIdxKey();
		keyUNameIdx.setRequiredName( existing.getRequiredName() );

		IInterNetURLProtocolByIsSecureIdxKey keyIsSecureIdx = schema.getInterNetBackingStore().getInterNetFactory().getFactoryURLProtocol().newByIsSecureIdxKey();
		keyIsSecureIdx.setRequiredIsSecure( existing.getRequiredIsSecure() );



		if( indexByUNameIdx != null ) {
			indexByUNameIdx.remove( keyUNameIdx );
		}

		if( indexByIsSecureIdx != null ) {
			if( indexByIsSecureIdx.containsKey( keyIsSecureIdx ) ) {
				indexByIsSecureIdx.get( keyIsSecureIdx ).remove( pkey );
				if( indexByIsSecureIdx.get( keyIsSecureIdx ).size() <= 0 ) {
					indexByIsSecureIdx.remove( keyIsSecureIdx );
				}
			}
		}


	}
	@Override
	public void deepDisposeURLProtocol( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetURLProtocolObj obj = readCachedURLProtocol( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public IInterNetURLProtocolObj lockURLProtocol( $implCommaIJavaOptAtomType$ pkey ) {
		IInterNetURLProtocolObj locked = null;
		IInterNetURLProtocol lockRec = schema.getInterNetBackingStore().getTableURLProtocol().lockDerived( null, pkey );
		if( lockRec != null ) {
				locked = schema.getURLProtocolTableObj().newInstance();
			locked.setRec( lockRec );
			locked.setPKey( lockRec.getPKey() );
			locked = (IInterNetURLProtocolObj)locked.realise();
		}
		else {
			throw new CFCollisionDetectedException( getClass(), "lockURLProtocol", pkey );
		}
		return( locked );
	}

	@Override
	public List<IInterNetURLProtocolObj> readAllURLProtocol() {
		return( readAllURLProtocol( false ) );
	}

	@Override
	public List<IInterNetURLProtocolObj> readAllURLProtocol( boolean forceRead ) {
		final String S_ProcName = "readAllURLProtocol";
		if( ( allURLProtocol == null ) || forceRead ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetURLProtocolObj> map = new HashMap<$implCommaIJavaOptAtomType$,IInterNetURLProtocolObj>();
			allURLProtocol = map;
			IInterNetURLProtocol[] recList = schema.getInterNetBackingStore().getTableURLProtocol().readAllDerived( null );
			IInterNetURLProtocol rec;
			IInterNetURLProtocolObj obj;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetURLProtocolObj realised = (IInterNetURLProtocolObj)obj.realise();
			}
		}
		int len = allURLProtocol.size();
		IInterNetURLProtocolObj arr[] = new IInterNetURLProtocolObj[len];
		Iterator<IInterNetURLProtocolObj> valIter = allURLProtocol.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IInterNetURLProtocolObj> arrayList = new ArrayList<IInterNetURLProtocolObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetURLProtocolObj> cmp = new Comparator<IInterNetURLProtocolObj>() {
			@Override
			public int compare( IInterNetURLProtocolObj lhs, IInterNetURLProtocolObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IInterNetURLProtocolObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public List<IInterNetURLProtocolObj> readCachedAllURLProtocol() {
		final String S_ProcName = "readCachedAllURLProtocol";
		ArrayList<IInterNetURLProtocolObj> arrayList = new ArrayList<IInterNetURLProtocolObj>();
		if( allURLProtocol != null ) {
			int len = allURLProtocol.size();
			IInterNetURLProtocolObj arr[] = new IInterNetURLProtocolObj[len];
			Iterator<IInterNetURLProtocolObj> valIter = allURLProtocol.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFArgumentOverflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
			}
			for( idx = 0; idx < len; idx ++ ) {
				arrayList.add( arr[idx] );
			}
		}
		Comparator<IInterNetURLProtocolObj> cmp = new Comparator<IInterNetURLProtocolObj>() {
			public int compare( IInterNetURLProtocolObj lhs, IInterNetURLProtocolObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public IInterNetURLProtocolObj readURLProtocolByIdIdx( int URLProtocolId )
	{
		return( readURLProtocolByIdIdx( URLProtocolId,
			false ) );
	}

	@Override
	public IInterNetURLProtocolObj readURLProtocolByIdIdx( int URLProtocolId, boolean forceRead )
	{
		IInterNetURLProtocolObj obj = readURLProtocol( URLProtocolId, forceRead );
		return( obj );
	}

	@Override
	public IInterNetURLProtocolObj readURLProtocolByUNameIdx( String Name )
	{
		return( readURLProtocolByUNameIdx( Name,
			false ) );
	}

	@Override
	public IInterNetURLProtocolObj readURLProtocolByUNameIdx( String Name, boolean forceRead )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< IInterNetURLProtocolByUNameIdxKey,
				IInterNetURLProtocolObj >();
		}
		IInterNetURLProtocolByUNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryURLProtocol().newByUNameIdxKey();
		key.setRequiredName( Name );
		IInterNetURLProtocolObj obj = null;
		if( ( ! forceRead ) && indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
		}
		else {
			IInterNetURLProtocol rec = schema.getInterNetBackingStore().getTableURLProtocol().readDerivedByUNameIdx( null,
				Name );
			if( rec != null ) {
				obj = schema.getURLProtocolTableObj().newInstance();
				obj.setRec( rec );
				obj.setPKey( rec.getPKey() );
				obj = (IInterNetURLProtocolObj)obj.realise();
			}
		}
		return( obj );
	}

	@Override
	public List<IInterNetURLProtocolObj> readURLProtocolByIsSecureIdx( boolean IsSecure )
	{
		return( readURLProtocolByIsSecureIdx( IsSecure,
			false ) );
	}

	@Override
	public List<IInterNetURLProtocolObj> readURLProtocolByIsSecureIdx( boolean IsSecure,
		boolean forceRead )
	{
		final String S_ProcName = "readURLProtocolByIsSecureIdx";
		IInterNetURLProtocolByIsSecureIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryURLProtocol().newByIsSecureIdxKey();
		key.setRequiredIsSecure( IsSecure );
		Map<$implCommaIJavaOptAtomType$, IInterNetURLProtocolObj> dict;
		if( indexByIsSecureIdx == null ) {
			indexByIsSecureIdx = new HashMap< IInterNetURLProtocolByIsSecureIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetURLProtocolObj > >();
		}
		if( ( ! forceRead ) && indexByIsSecureIdx.containsKey( key ) ) {
			dict = indexByIsSecureIdx.get( key );
		}
		else {
			dict = new HashMap<$implCommaIJavaOptAtomType$, IInterNetURLProtocolObj>();
			IInterNetURLProtocolObj obj;
			IInterNetURLProtocol[] recList = schema.getInterNetBackingStore().getTableURLProtocol().readDerivedByIsSecureIdx( null,
				IsSecure );
			IInterNetURLProtocol rec;
			for( int idx = 0; idx < recList.length; idx ++ ) {
				rec = recList[ idx ];
				obj = schema.getURLProtocolTableObj().newInstance();
				obj.setPKey( rec.getPKey() );
				obj.setRec( rec );
				IInterNetURLProtocolObj realised = (IInterNetURLProtocolObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByIsSecureIdx.put( key, dict );
		}
		int len = dict.size();
		IInterNetURLProtocolObj arr[] = new IInterNetURLProtocolObj[len];
		Iterator<IInterNetURLProtocolObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<IInterNetURLProtocolObj> arrayList = new ArrayList<IInterNetURLProtocolObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<IInterNetURLProtocolObj> cmp = new Comparator<IInterNetURLProtocolObj>() {
			@Override
			public int compare( IInterNetURLProtocolObj lhs, IInterNetURLProtocolObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<IInterNetURLProtocolObj> sortedList = arrayList;
		return( sortedList );
	}

	@Override
	public IInterNetURLProtocolObj readCachedURLProtocolByIdIdx( int URLProtocolId )
	{
		IInterNetURLProtocolObj obj = null;
		obj = readCachedURLProtocol( URLProtocolId );
		return( obj );
	}

	@Override
	public IInterNetURLProtocolObj readCachedURLProtocolByUNameIdx( String Name )
	{
		IInterNetURLProtocolObj obj = null;
		IInterNetURLProtocolByUNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryURLProtocol().newByUNameIdxKey();
		key.setRequiredName( Name );
		if( indexByUNameIdx != null ) {
			if( indexByUNameIdx.containsKey( key ) ) {
				obj = indexByUNameIdx.get( key );
			}
			else {
				Iterator<IInterNetURLProtocolObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getRec().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<IInterNetURLProtocolObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	@Override
	public List<IInterNetURLProtocolObj> readCachedURLProtocolByIsSecureIdx( boolean IsSecure )
	{
		final String S_ProcName = "readCachedURLProtocolByIsSecureIdx";
		IInterNetURLProtocolByIsSecureIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryURLProtocol().newByIsSecureIdxKey();
		key.setRequiredIsSecure( IsSecure );
		ArrayList<IInterNetURLProtocolObj> arrayList = new ArrayList<IInterNetURLProtocolObj>();
		if( indexByIsSecureIdx != null ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetURLProtocolObj> dict;
			if( indexByIsSecureIdx.containsKey( key ) ) {
				dict = indexByIsSecureIdx.get( key );
				int len = dict.size();
				IInterNetURLProtocolObj arr[] = new IInterNetURLProtocolObj[len];
				Iterator<IInterNetURLProtocolObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFArgumentOverflowException( getClass(),
							S_ProcName,
							0,
							"idx",
							idx,
							len );
				}
				for( idx = 0; idx < len; idx ++ ) {
					arrayList.add( arr[idx] );
				}
			}
		}
		else {
			IInterNetURLProtocolObj obj;
			Iterator<IInterNetURLProtocolObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getRec().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<IInterNetURLProtocolObj> cmp = new Comparator<IInterNetURLProtocolObj>() {
			@Override
			public int compare( IInterNetURLProtocolObj lhs, IInterNetURLProtocolObj rhs ) {
				if( lhs == null ) {
					if( rhs == null ) {
						return( 0 );
					}
					else {
						return( -1 );
					}
				}
				else if( rhs == null ) {
					return( 1 );
				}
				else {
					$implCommaIJavaOptAtomType$ lhsPKey = lhs.getPKey();
					$implCommaIJavaOptAtomType$ rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	@Override
	public void deepDisposeURLProtocolByIdIdx( int URLProtocolId )
	{
		IInterNetURLProtocolObj obj = readCachedURLProtocolByIdIdx( URLProtocolId );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeURLProtocolByUNameIdx( String Name )
	{
		IInterNetURLProtocolObj obj = readCachedURLProtocolByUNameIdx( Name );
		if( obj != null ) {
			obj.forget();
		}
	}

	@Override
	public void deepDisposeURLProtocolByIsSecureIdx( boolean IsSecure )
	{
		final String S_ProcName = "deepDisposeURLProtocolByIsSecureIdx";
		IInterNetURLProtocolObj obj;
		List<IInterNetURLProtocolObj> arrayList = readCachedURLProtocolByIsSecureIdx( IsSecure );
		if( arrayList != null )  {
			Iterator<IInterNetURLProtocolObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	@Override
	public IInterNetURLProtocolObj updateURLProtocol( IInterNetURLProtocolObj Obj ) {
		IInterNetURLProtocolObj obj = Obj;
		schema.getInterNetBackingStore().getTableURLProtocol().updateURLProtocol( null,
			Obj.getURLProtocolRec() );
		obj = (IInterNetURLProtocolObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	@Override
	public void deleteURLProtocol( IInterNetURLProtocolObj Obj ) {
		IInterNetURLProtocolObj obj = Obj;
		schema.getInterNetBackingStore().getTableURLProtocol().deleteURLProtocol( null,
			obj.getURLProtocolRec() );
		Obj.forget();
	}

	@Override
	public void deleteURLProtocolByIdIdx( int URLProtocolId )
	{
		IInterNetURLProtocolObj obj = readURLProtocol(URLProtocolId);
		if( obj != null ) {
			IInterNetURLProtocolEditObj editObj = (IInterNetURLProtocolEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (IInterNetURLProtocolEditObj)obj.beginEdit();
				if( editObj != null ) {
					editStarted = true;
				}
				else {
					editStarted = false;
				}
			}
			else {
				editStarted = false;
			}
			if( editObj != null ) {
				editObj.deleteInstance();
				if( editStarted ) {
					editObj.endEdit();
				}
			}
			obj.forget();
		}
		deepDisposeURLProtocolByIdIdx( URLProtocolId );
	}

	@Override
	public void deleteURLProtocolByUNameIdx( String Name )
	{
		if( indexByUNameIdx == null ) {
			indexByUNameIdx = new HashMap< IInterNetURLProtocolByUNameIdxKey,
				IInterNetURLProtocolObj >();
		}
		IInterNetURLProtocolByUNameIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryURLProtocol().newByUNameIdxKey();
		key.setRequiredName( Name );
		IInterNetURLProtocolObj obj = null;
		if( indexByUNameIdx.containsKey( key ) ) {
			obj = indexByUNameIdx.get( key );
			schema.getInterNetBackingStore().getTableURLProtocol().deleteURLProtocolByUNameIdx( null,
				Name );
			obj.forget();
		}
		else {
			schema.getInterNetBackingStore().getTableURLProtocol().deleteURLProtocolByUNameIdx( null,
				Name );
		}
		deepDisposeURLProtocolByUNameIdx( Name );
	}

	@Override
	public void deleteURLProtocolByIsSecureIdx( boolean IsSecure )
	{
		IInterNetURLProtocolByIsSecureIdxKey key = schema.getInterNetBackingStore().getInterNetFactory().getFactoryURLProtocol().newByIsSecureIdxKey();
		key.setRequiredIsSecure( IsSecure );
		if( indexByIsSecureIdx == null ) {
			indexByIsSecureIdx = new HashMap< IInterNetURLProtocolByIsSecureIdxKey,
				Map< $implCommaIJavaOptAtomType$, IInterNetURLProtocolObj > >();
		}
		if( indexByIsSecureIdx.containsKey( key ) ) {
			Map<$implCommaIJavaOptAtomType$, IInterNetURLProtocolObj> dict = indexByIsSecureIdx.get( key );
			schema.getInterNetBackingStore().getTableURLProtocol().deleteURLProtocolByIsSecureIdx( null,
				IsSecure );
			Iterator<IInterNetURLProtocolObj> iter = dict.values().iterator();
			IInterNetURLProtocolObj obj;
			List<IInterNetURLProtocolObj> toForget = new LinkedList<IInterNetURLProtocolObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByIsSecureIdx.remove( key );
		}
		else {
			schema.getInterNetBackingStore().getTableURLProtocol().deleteURLProtocolByIsSecureIdx( null,
				IsSecure );
		}
		deepDisposeURLProtocolByIsSecureIdx( IsSecure );
	}
}