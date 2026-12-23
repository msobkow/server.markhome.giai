/*
 *	server.markhome.giai.v1_1.ycf.v2_13.cfcore - Guided Intelligence Architecture Implementation v1.1 Yorkton Code Fractal 2.13 Code Fractal Core
 *
 *	Copyright (c) 2016-2027 Mark Stephen Sobkow (mail:mark.sobkow@gmail.com)
 *
 *	LICENSE INFORMATION
 *
 *	The GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Core source code components are Licensed under the GiAI Ethical General Public License, Version 1.1 or later,
 *	or under a GiAI Ethical Commercial License, Version 1.1 or later (see samples for details about what capabilties each Commercial License grants.) To purchase GiAI 1.1 Ethical Commercial
 *	Licenses, contact Mark Stephen Sobkow at mail:mark.sobkow@gmail.com and negotiate terms to cover your legal requirements for your product and tool development plans, arrange payment
 *	using Canadian legal currency transfer facilities, and receive your customized Commercial License granting permission to extend, enhance, and possibly modify the licensed code.  The
 *	specific terms of the Commercial License grants are negotiated on a per-client basis.
 *
 *	GiAI 1.1 Yorkton Code Fractal 2.13 Code Fractal Core is an "ethical" projects because all of the source code requires that users, developers, integrators, or distributors of any kind that
 *	rely on this code base are required to comply with International Human Rights Treaties as signed on to by Canada and interpreted by our Supreme Court of Canada, usually through Canadian
 *	Charter of Rights cases.  The Canadian Charter of Rights isn't a perfect document, but in combination with our Treaty Agreements and Supreme Court interpretations, it provides solid guarantees
 *	of mutual respect, a healthy environment, the opportunities for personal growth and gain, the right to own property, the right to make political and religious choices as you see fit, and to
 *	expect to be treated with a modicum of courtesy in public.  These rights don't just apply to Canadian Citizens, but to anybody who is in Canada that is a Human Being regardless of race,
 *	creed, sex, or sexual orientation.  The sole exception I impose to the usual Supreme Court of Canada rulings is that the GiAI Ethical licenses DO NOT recognize the use of the "Notwithstanding
 *	Clause" of the Canadian Constitution to override the HUMAN RIGHTS guaranteed by the Canadian Charter of Rights. Human Rights are endemic to being a human being and may NOT be overridden nor
 *	taken away at the stroke of a pen by any level of government in Canada or elsewhere.
 *
 *	No exceptions.
 *
 *	Our Human Rights are a key aspect of what it means to be Canadian.
 *
 *	Because the key technologies of GiAI are licensed under Ethical GPL and Ethical LGPL terms, only civilized nations that respect human rights as described by the Canadian
 *	Charter of Rights and interpreted by the Canadian Supreme Court are allowed access to the GiAI technology. If your nation is guilty of war crimes, genocide, invading other
 *	nations, assaulting other nations physically, psychologically, or financially, or any other similar violation of the fundamental human right to life and the pursuit of a
 *	happy, secure, safe environment to enjoy it in, you are denied access until such time as you can demonstrate consistently civilized behaviour and that the systemic Human
 *	Rights Issues with your Nation, State, Territory, Province, District, or Region have been addressed and will not recur. Until such time as the issues have been addressed,
 *	no business, organization, group, department, government, agency, or other legal entity within the boundaries of the affected legal domain has the authority to leverage
 *	or even possess GiAI technology.
 *
 *
 *	COMMERCIAL LICENSE OPTIONS
 *
 *	In the event that you purchase an Ethical Commercial Development License, your License will be terminated if your organization distributes the application source
 *	code externally, allows external users to access the resulting applications, or the organization is rebranded, merged, or restructured, or if you violate International
 *	or Canadian Legal Restrictions on Software Development and Deployment, or if your nation, state, province, or territory violates human rights as described above. An
 *	Ethical Development License grants the right to leverage the GiAI technology on internal projects, usually with internal modifications and changes made to suit the
 *	business environment of the client, but not to deploy or expose the software so implemented for use by external agents of any capacity to the organization. Only
 *	direct employees of the organization may even use the resulting software.
 *
 *	In the event that you purchase an Ethical Commercial Deployment License, you are granted the rights of an Ethical Commercial Development License, and additionally granted
 *	the right to distribute unmodified GiAI code that your application needs so that the general public can access and use your application and code base, including any
 *	organizational or business partners that you may have.
 *
 *	In the event that you purchase an Ethical Commercial Distribution License, you are granted the rights of an Ethical Commercial Deployment License, and additionally
 *	granted the right to distribute GiAI code that has been customized and modified for your application needs so that the general public can access and use your application
 *	and code base.
 *
 *	In the event that you purchase an Ethical Transferrable Commercial License, you are granted the rights of an Ethical Commercial Distribution License, and additionally
 *	granted the rights to transfer your to transfer your Ethical Commercial Distribution License and Code Based to another entity of the same or smaller scope and scale of
 *	service provisioning, divesting yourself of the asset (presumably at a profit to the organization.) If the transferee serves a larger community or is a larger organization,
 *	the terms of the license have to be renegotiated and adjusted accordingly.
 *
 *	Any one of these Licenses comprises your organization's "License". You may not use these files nor derive variations of them except in compliance with the License or
 *	Commercial License applicable to the source code files in question.
 *
 *	The GiAI Ethical Library General Public License, Version 1.1, the GiAI Ethical General Public License, Version 1.1, and the Samples of the GiAI Commercial License permission
 *	grants, Version 1.1 are available at the following URL.  You should also have received samples of the various GiAI licenses with this module of application code or
 *	driver data as applicable to the module and/or sub-elements of the module.
 *
 *		https://msobkow.github.io/mark-stephen-sobkows-licenses/
 *
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GiAI-1.1-Ethical-Library-General-Public-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Development-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Deployment-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Ethical-Commercial-Distribution-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/Sample-GiAI-1.1-Transferrable-Ethical-Commercial-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-GPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/GNU-LGPL-3.0-With-Classpath-Exception-License.txt
 *	    https://github.com/msobkow/server.markhome.giai/blob/main/src/main/doc/giai-html/mark-stephen-sobkows-licenses/APACHE-2.0-License.txt
 *
 *	You may obtain copies of the General Public License and Library General Public License at the following URL if copies have not been included with this source code module:
 *
 *	    http://gnu.org/
 *
 *	You may obtain copies of the Apache License URL if copies have not been included with this source code module:
 *
 *	    http://apache.org/
 *
 *	Unless required by applicable law or agreed to in writing, software distributed under the Licenses is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OF ANY KIND,
 *	either express or implied, unless required by International Law and Treaty Agreements with Canada as a Signatory as interpreted by the International Criminal Court, the Canadian
 *	Constition, the Canadian Charter of Rights, or Canadian Federal Law as interpreted by our Supreme Court of Canada.  See the Licenses for the specific language governing permissions
 *	and limitations under the Licenses.
 *
 *	If you wish to modify and use this code without publishing your changes, or integrate it with proprietary code, please contact Mark Stephen Sobkow for a commercial license
 *	at mail:mark.sobkow@gmail.com.
 *
 *	SPDX-License-Identifier: LicenseRef-GiAI-1.1-Ethical-General-Public-License
 */

package server.markhome.giai.v1_1.ycf.v2_13.cfcore;

import java.math.*;
import java.sql.*;
import java.text.*;
import java.util.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.*;
import server.markhome.giai.v1_1.ycf.v2_13.cflib.cflib.xml.*;
import server.markhome.giai.v1_1.ycf.v2_13.cfcore.cfgenkb.*;

public class CFGenKbGelCacheTableObj
	implements ICFGenKbGelCacheTableObj
{
	protected ICFGenKbSchemaObj schema;
	private Map<CFGenKbGelCachePKey, ICFGenKbGelCacheObj> members;
	private Map<CFGenKbGelCachePKey, ICFGenKbGelCacheObj> allGelCache;
	private Map< CFGenKbGelCacheByTenantIdxKey,
		Map<CFGenKbGelCachePKey, ICFGenKbGelCacheObj > > indexByTenantIdx;
	private Map< CFGenKbGelCacheByAltIdxKey,
		ICFGenKbGelCacheObj > indexByAltIdx;
	public static String TABLE_NAME = "GelCache";
	public static String TABLE_DBNAME = "gelcache";

	public CFGenKbGelCacheTableObj() {
		schema = null;
		members = new HashMap<CFGenKbGelCachePKey, ICFGenKbGelCacheObj>();
		allGelCache = null;
		indexByTenantIdx = null;
		indexByAltIdx = null;
	}

	public CFGenKbGelCacheTableObj( ICFGenKbSchemaObj argSchema ) {
		schema = (ICFGenKbSchemaObj)argSchema;
		members = new HashMap<CFGenKbGelCachePKey, ICFGenKbGelCacheObj>();
		allGelCache = null;
		indexByTenantIdx = null;
		indexByAltIdx = null;
	}

	public ICFGenKbSchemaObj getSchema() {
		return( schema );
	}

	public void setSchema( ICFGenKbSchemaObj value ) {
		schema = (ICFGenKbSchemaObj)value;
	}

	public String getTableName() {
		return( TABLE_NAME );
	}

	public String getTableDbName() {
		return( TABLE_DBNAME );
	}

	public Class getObjQualifyingClass() {
		return( null );
	}


	public void minimizeMemory() {
		allGelCache = null;
		indexByTenantIdx = null;
		indexByAltIdx = null;
		List<ICFGenKbGelCacheObj> toForget = new LinkedList<ICFGenKbGelCacheObj>();
		ICFGenKbGelCacheObj cur = null;
		Iterator<ICFGenKbGelCacheObj> iter = members.values().iterator();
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
	 *	CFGenKbGelCacheObj.
	 */
	public ICFGenKbGelCacheObj newInstance() {
		ICFGenKbGelCacheObj inst = new CFGenKbGelCacheObj( schema );
		return( inst );
	}

	/**
	 *	If your implementation subclasses the objects,
	 *	you'll want to overload the constructByClassCode()
	 *	implementation to return your implementation's
	 *	instances instead of the base implementation.
	 *
	 *	This is the sole factory for instances derived from
	 *	CFGenKbGelCacheObj.
	 */
	public ICFGenKbGelCacheEditObj newEditInstance( ICFGenKbGelCacheObj orig ) {
		ICFGenKbGelCacheEditObj edit = new CFGenKbGelCacheEditObj( orig );
		return( edit );
	}

	public ICFGenKbGelCacheObj realiseGelCache( ICFGenKbGelCacheObj Obj ) {
		ICFGenKbGelCacheObj obj = Obj;
		CFGenKbGelCachePKey pkey = obj.getPKey();
		ICFGenKbGelCacheObj keepObj = null;
		if( members.containsKey( pkey ) && ( null != members.get( pkey ) ) ) {
			ICFGenKbGelCacheObj existingObj = members.get( pkey );
			keepObj = existingObj;

			/*
			 *	We always rebind the data because if we're being called, some index has
			 *	been updated and is refreshing it's data, which may or may not have changed
			 */

			// Detach object from alternate and duplicate indexes, leave PKey alone

			if( indexByTenantIdx != null ) {
				CFGenKbGelCacheByTenantIdxKey keyTenantIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFGenKbGelCachePKey, ICFGenKbGelCacheObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.remove( keepObj.getPKey() );
					if( mapTenantIdx.size() <= 0 ) {
						indexByTenantIdx.remove( keyTenantIdx );
					}
				}
			}

			if( indexByAltIdx != null ) {
				CFGenKbGelCacheByAltIdxKey keyAltIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newAltIdxKey();
				keyAltIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyAltIdx.setRequiredCacheName( keepObj.getRequiredCacheName() );
				indexByAltIdx.remove( keyAltIdx );
			}

			keepObj.setBuff( Obj.getBuff() );
			// Attach new object to alternate and duplicate indexes -- PKey stay stable

			if( indexByTenantIdx != null ) {
				CFGenKbGelCacheByTenantIdxKey keyTenantIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFGenKbGelCachePKey, ICFGenKbGelCacheObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByAltIdx != null ) {
				CFGenKbGelCacheByAltIdxKey keyAltIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newAltIdxKey();
				keyAltIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyAltIdx.setRequiredCacheName( keepObj.getRequiredCacheName() );
				indexByAltIdx.put( keyAltIdx, keepObj );
			}

			if( allGelCache != null ) {
				allGelCache.put( keepObj.getPKey(), keepObj );
			}
		}
		else {
			keepObj = obj;
			keepObj.setIsNew( false );

			// Attach new object to PKey, all, alternate, and duplicate indexes
			members.put( keepObj.getPKey(), keepObj );
			if( allGelCache != null ) {
				allGelCache.put( keepObj.getPKey(), keepObj );
			}

			if( indexByTenantIdx != null ) {
				CFGenKbGelCacheByTenantIdxKey keyTenantIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newTenantIdxKey();
				keyTenantIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				Map<CFGenKbGelCachePKey, ICFGenKbGelCacheObj > mapTenantIdx = indexByTenantIdx.get( keyTenantIdx );
				if( mapTenantIdx != null ) {
					mapTenantIdx.put( keepObj.getPKey(), keepObj );
				}
			}

			if( indexByAltIdx != null ) {
				CFGenKbGelCacheByAltIdxKey keyAltIdx =
					((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newAltIdxKey();
				keyAltIdx.setRequiredTenantId( keepObj.getRequiredTenantId() );
				keyAltIdx.setRequiredCacheName( keepObj.getRequiredCacheName() );
				indexByAltIdx.put( keyAltIdx, keepObj );
			}

		}
		return( keepObj );
	}

	public ICFGenKbGelCacheObj createGelCache( ICFGenKbGelCacheObj Obj ) {
		ICFGenKbGelCacheObj obj = Obj;
		CFGenKbGelCacheBuff buff = obj.getGelCacheBuff();
		((ICFGenKbSchema)schema.getBackingStore()).getTableGelCache().createGelCache(
			schema.getAuthorization(),
			buff );
		obj.copyBuffToPKey();
		obj = obj.realise();
		obj.endEdit();
		return( obj );
	}

	public ICFGenKbGelCacheObj readGelCache( CFGenKbGelCachePKey pkey ) {
		return( readGelCache( pkey, false ) );
	}

	public ICFGenKbGelCacheObj readGelCache( CFGenKbGelCachePKey pkey, boolean forceRead ) {
		ICFGenKbGelCacheObj obj = null;
		if( ( ! forceRead ) && members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		else {
			CFGenKbGelCacheBuff readBuff = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelCache().readDerivedByIdIdx( schema.getAuthorization(),
				pkey.getRequiredTenantId(),
				pkey.getRequiredGelCacheId() );
			if( readBuff != null ) {
				obj = schema.getGelCacheTableObj().newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newPKey() );
				obj.setBuff( readBuff );
				obj = (ICFGenKbGelCacheObj)obj.realise();
			}
		}
		return( obj );
	}

	public ICFGenKbGelCacheObj readCachedGelCache( CFGenKbGelCachePKey pkey ) {
		ICFGenKbGelCacheObj obj = null;
		if( members.containsKey( pkey ) ) {
			obj = members.get( pkey );
		}
		return( obj );
	}

	public void reallyDeepDisposeGelCache( ICFGenKbGelCacheObj obj )
	{
		final String S_ProcName = "CFGenKbGelCacheTableObj.reallyDeepDisposeGelCache() ";
		String classCode;
		if( obj == null ) {
			return;
		}
		CFGenKbGelCachePKey pkey = obj.getPKey();
		ICFGenKbGelCacheObj existing = readCachedGelCache( pkey );
		if( existing == null ) {
			return;
		}
		members.remove( pkey );
		CFGenKbGelCacheByTenantIdxKey keyTenantIdx = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newTenantIdxKey();
		keyTenantIdx.setRequiredTenantId( existing.getRequiredTenantId() );

		CFGenKbGelCacheByAltIdxKey keyAltIdx = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newAltIdxKey();
		keyAltIdx.setRequiredTenantId( existing.getRequiredTenantId() );
		keyAltIdx.setRequiredCacheName( existing.getRequiredCacheName() );



		if( indexByTenantIdx != null ) {
			if( indexByTenantIdx.containsKey( keyTenantIdx ) ) {
				indexByTenantIdx.get( keyTenantIdx ).remove( pkey );
				if( indexByTenantIdx.get( keyTenantIdx ).size() <= 0 ) {
					indexByTenantIdx.remove( keyTenantIdx );
				}
			}
		}

		if( indexByAltIdx != null ) {
			indexByAltIdx.remove( keyAltIdx );
		}


	}
	public void deepDisposeGelCache( CFGenKbGelCachePKey pkey ) {
		ICFGenKbGelCacheObj obj = readCachedGelCache( pkey );
		if( obj != null ) {
			obj.forget();
		}
	}

	public ICFGenKbGelCacheObj lockGelCache( CFGenKbGelCachePKey pkey ) {
		ICFGenKbGelCacheObj locked = null;
		CFGenKbGelCacheBuff lockBuff = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelCache().lockDerived( schema.getAuthorization(), pkey );
		if( lockBuff != null ) {
				locked = schema.getGelCacheTableObj().newInstance();
			locked.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newPKey() );
			locked.setBuff( lockBuff );
			locked = (ICFGenKbGelCacheObj)locked.realise();
		}
		else {
			throw new CFLibCollisionDetectedException( getClass(), "lockGelCache", pkey );
		}
		return( locked );
	}

	public List<ICFGenKbGelCacheObj> readAllGelCache() {
		return( readAllGelCache( false ) );
	}

	public List<ICFGenKbGelCacheObj> readAllGelCache( boolean forceRead ) {
		final String S_ProcName = "readAllGelCache";
		if( ( allGelCache == null ) || forceRead ) {
			Map<CFGenKbGelCachePKey, ICFGenKbGelCacheObj> map = new HashMap<CFGenKbGelCachePKey,ICFGenKbGelCacheObj>();
			allGelCache = map;
			CFGenKbGelCacheBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelCache().readAllDerived( schema.getAuthorization() );
			CFGenKbGelCacheBuff buff;
			ICFGenKbGelCacheObj obj;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newPKey() );
				obj.setBuff( buff );
				ICFGenKbGelCacheObj realised = (ICFGenKbGelCacheObj)obj.realise();
			}
		}
		int len = allGelCache.size();
		ICFGenKbGelCacheObj arr[] = new ICFGenKbGelCacheObj[len];
		Iterator<ICFGenKbGelCacheObj> valIter = allGelCache.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFGenKbGelCacheObj> arrayList = new ArrayList<ICFGenKbGelCacheObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbGelCacheObj> cmp = new Comparator<ICFGenKbGelCacheObj>() {
			public int compare( ICFGenKbGelCacheObj lhs, ICFGenKbGelCacheObj rhs ) {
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
					CFGenKbGelCachePKey lhsPKey = lhs.getPKey();
					CFGenKbGelCachePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbGelCacheObj> sortedList = arrayList;
		return( sortedList );
	}

	public List<ICFGenKbGelCacheObj> readCachedAllGelCache() {
		final String S_ProcName = "readCachedAllGelCache";
		ArrayList<ICFGenKbGelCacheObj> arrayList = new ArrayList<ICFGenKbGelCacheObj>();
		if( allGelCache != null ) {
			int len = allGelCache.size();
			ICFGenKbGelCacheObj arr[] = new ICFGenKbGelCacheObj[len];
			Iterator<ICFGenKbGelCacheObj> valIter = allGelCache.values().iterator();
			int idx = 0;
			while( ( idx < len ) && valIter.hasNext() ) {
				arr[idx++] = valIter.next();
			}
			if( idx < len ) {
				throw new CFLibArgumentUnderflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
			}
			else if( valIter.hasNext() ) {
				throw new CFLibArgumentOverflowException( getClass(),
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
		Comparator<ICFGenKbGelCacheObj> cmp = new Comparator<ICFGenKbGelCacheObj>() {
			public int compare( ICFGenKbGelCacheObj lhs, ICFGenKbGelCacheObj rhs ) {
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
					CFGenKbGelCachePKey lhsPKey = lhs.getPKey();
					CFGenKbGelCachePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFGenKbGelCacheObj readGelCacheByIdIdx( long TenantId,
		long GelCacheId )
	{
		return( readGelCacheByIdIdx( TenantId,
			GelCacheId,
			false ) );
	}

	public ICFGenKbGelCacheObj readGelCacheByIdIdx( long TenantId,
		long GelCacheId, boolean forceRead )
	{
		CFGenKbGelCachePKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		ICFGenKbGelCacheObj obj = readGelCache( pkey, forceRead );
		return( obj );
	}

	public List<ICFGenKbGelCacheObj> readGelCacheByTenantIdx( long TenantId )
	{
		return( readGelCacheByTenantIdx( TenantId,
			false ) );
	}

	public List<ICFGenKbGelCacheObj> readGelCacheByTenantIdx( long TenantId,
		boolean forceRead )
	{
		final String S_ProcName = "readGelCacheByTenantIdx";
		CFGenKbGelCacheByTenantIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		Map<CFGenKbGelCachePKey, ICFGenKbGelCacheObj> dict;
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< CFGenKbGelCacheByTenantIdxKey,
				Map< CFGenKbGelCachePKey, ICFGenKbGelCacheObj > >();
		}
		if( ( ! forceRead ) && indexByTenantIdx.containsKey( key ) ) {
			dict = indexByTenantIdx.get( key );
		}
		else {
			dict = new HashMap<CFGenKbGelCachePKey, ICFGenKbGelCacheObj>();
			ICFGenKbGelCacheObj obj;
			CFGenKbGelCacheBuff[] buffList = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelCache().readDerivedByTenantIdx( schema.getAuthorization(),
				TenantId );
			CFGenKbGelCacheBuff buff;
			for( int idx = 0; idx < buffList.length; idx ++ ) {
				buff = buffList[ idx ];
				obj = schema.getGelCacheTableObj().newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newPKey() );
				obj.setBuff( buff );
				ICFGenKbGelCacheObj realised = (ICFGenKbGelCacheObj)obj.realise();
				dict.put( realised.getPKey(), realised );
			}
			indexByTenantIdx.put( key, dict );
		}
		int len = dict.size();
		ICFGenKbGelCacheObj arr[] = new ICFGenKbGelCacheObj[len];
		Iterator<ICFGenKbGelCacheObj> valIter = dict.values().iterator();
		int idx = 0;
		while( ( idx < len ) && valIter.hasNext() ) {
			arr[idx++] = valIter.next();
		}
		if( idx < len ) {
			throw new CFLibArgumentUnderflowException( getClass(),
				S_ProcName,
				0,
				"idx",
				idx,
				len );
		}
		else if( valIter.hasNext() ) {
			throw new CFLibArgumentOverflowException( getClass(),
					S_ProcName,
					0,
					"idx",
					idx,
					len );
		}
		ArrayList<ICFGenKbGelCacheObj> arrayList = new ArrayList<ICFGenKbGelCacheObj>(len);
		for( idx = 0; idx < len; idx ++ ) {
			arrayList.add( arr[idx] );
		}

		Comparator<ICFGenKbGelCacheObj> cmp = new Comparator<ICFGenKbGelCacheObj>() {
			public int compare( ICFGenKbGelCacheObj lhs, ICFGenKbGelCacheObj rhs ) {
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
					CFGenKbGelCachePKey lhsPKey = lhs.getPKey();
					CFGenKbGelCachePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		List<ICFGenKbGelCacheObj> sortedList = arrayList;
		return( sortedList );
	}

	public ICFGenKbGelCacheObj readGelCacheByAltIdx( long TenantId,
		String CacheName )
	{
		return( readGelCacheByAltIdx( TenantId,
			CacheName,
			false ) );
	}

	public ICFGenKbGelCacheObj readGelCacheByAltIdx( long TenantId,
		String CacheName, boolean forceRead )
	{
		if( indexByAltIdx == null ) {
			indexByAltIdx = new HashMap< CFGenKbGelCacheByAltIdxKey,
				ICFGenKbGelCacheObj >();
		}
		CFGenKbGelCacheByAltIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newAltIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCacheName( CacheName );
		ICFGenKbGelCacheObj obj = null;
		if( ( ! forceRead ) && indexByAltIdx.containsKey( key ) ) {
			obj = indexByAltIdx.get( key );
		}
		else {
			CFGenKbGelCacheBuff buff = ((ICFGenKbSchema)schema.getBackingStore()).getTableGelCache().readDerivedByAltIdx( schema.getAuthorization(),
				TenantId,
				CacheName );
			if( buff != null ) {
				obj = schema.getGelCacheTableObj().newInstance();
				obj.setPKey( ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newPKey() );
				obj.setBuff( buff );
				obj = (ICFGenKbGelCacheObj)obj.realise();
			}
		}
		return( obj );
	}

	public ICFGenKbGelCacheObj readCachedGelCacheByIdIdx( long TenantId,
		long GelCacheId )
	{
		ICFGenKbGelCacheObj obj = null;
		CFGenKbGelCachePKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		obj = readCachedGelCache( pkey );
		return( obj );
	}

	public List<ICFGenKbGelCacheObj> readCachedGelCacheByTenantIdx( long TenantId )
	{
		final String S_ProcName = "readCachedGelCacheByTenantIdx";
		CFGenKbGelCacheByTenantIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		ArrayList<ICFGenKbGelCacheObj> arrayList = new ArrayList<ICFGenKbGelCacheObj>();
		if( indexByTenantIdx != null ) {
			Map<CFGenKbGelCachePKey, ICFGenKbGelCacheObj> dict;
			if( indexByTenantIdx.containsKey( key ) ) {
				dict = indexByTenantIdx.get( key );
				int len = dict.size();
				ICFGenKbGelCacheObj arr[] = new ICFGenKbGelCacheObj[len];
				Iterator<ICFGenKbGelCacheObj> valIter = dict.values().iterator();
				int idx = 0;
				while( ( idx < len ) && valIter.hasNext() ) {
					arr[idx++] = valIter.next();
				}
				if( idx < len ) {
					throw new CFLibArgumentUnderflowException( getClass(),
						S_ProcName,
						0,
						"idx",
						idx,
						len );
				}
				else if( valIter.hasNext() ) {
					throw new CFLibArgumentOverflowException( getClass(),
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
			ICFGenKbGelCacheObj obj;
			Iterator<ICFGenKbGelCacheObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) == 0 ) {
						arrayList.add( obj );
					}
				}
			}
		}
		Comparator<ICFGenKbGelCacheObj> cmp = new Comparator<ICFGenKbGelCacheObj>() {
			public int compare( ICFGenKbGelCacheObj lhs, ICFGenKbGelCacheObj rhs ) {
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
					CFGenKbGelCachePKey lhsPKey = lhs.getPKey();
					CFGenKbGelCachePKey rhsPKey = rhs.getPKey();
					int ret = lhsPKey.compareTo( rhsPKey );
					return( ret );
				}
			}
		};
		Collections.sort( arrayList, cmp );
		return( arrayList );
	}

	public ICFGenKbGelCacheObj readCachedGelCacheByAltIdx( long TenantId,
		String CacheName )
	{
		ICFGenKbGelCacheObj obj = null;
		CFGenKbGelCacheByAltIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newAltIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCacheName( CacheName );
		if( indexByAltIdx != null ) {
			if( indexByAltIdx.containsKey( key ) ) {
				obj = indexByAltIdx.get( key );
			}
			else {
				Iterator<ICFGenKbGelCacheObj> valIter = members.values().iterator();
				while( ( obj == null ) && valIter.hasNext() ) {
					obj = valIter.next();
					if( obj != null ) {
						if( obj.getBuff().compareTo( key ) != 0 ) {
							obj = null;
						}
					}
				}
			}
		}
		else {
			Iterator<ICFGenKbGelCacheObj> valIter = members.values().iterator();
			while( valIter.hasNext() ) {
				obj = valIter.next();
				if( obj != null ) {
					if( obj.getBuff().compareTo( key ) != 0 ) {
						obj = null;
					}
				}
			}
		}
		return( obj );
	}

	public void deepDisposeGelCacheByIdIdx( long TenantId,
		long GelCacheId )
	{
		ICFGenKbGelCacheObj obj = readCachedGelCacheByIdIdx( TenantId,
				GelCacheId );
		if( obj != null ) {
			obj.forget();
		}
	}

	public void deepDisposeGelCacheByTenantIdx( long TenantId )
	{
		final String S_ProcName = "deepDisposeGelCacheByTenantIdx";
		ICFGenKbGelCacheObj obj;
		List<ICFGenKbGelCacheObj> arrayList = readCachedGelCacheByTenantIdx( TenantId );
		if( arrayList != null )  {
			Iterator<ICFGenKbGelCacheObj> arrayIter = arrayList.iterator();
			while( arrayIter.hasNext() ) {
				obj = arrayIter.next();
				if( obj != null ) {
					obj.forget();
				}
			}
		}
	}

	public void deepDisposeGelCacheByAltIdx( long TenantId,
		String CacheName )
	{
		ICFGenKbGelCacheObj obj = readCachedGelCacheByAltIdx( TenantId,
				CacheName );
		if( obj != null ) {
			obj.forget();
		}
	}

	public ICFGenKbGelCacheObj updateGelCache( ICFGenKbGelCacheObj Obj ) {
		ICFGenKbGelCacheObj obj = Obj;
		((ICFGenKbSchema)schema.getBackingStore()).getTableGelCache().updateGelCache( schema.getAuthorization(),
			Obj.getGelCacheBuff() );
		obj = (ICFGenKbGelCacheObj)Obj.realise();
		obj.endEdit();
		return( obj );
	}

	public void deleteGelCache( ICFGenKbGelCacheObj Obj ) {
		ICFGenKbGelCacheObj obj = Obj;
		((ICFGenKbSchema)schema.getBackingStore()).getTableGelCache().deleteGelCache( schema.getAuthorization(),
			obj.getGelCacheBuff() );
		Obj.forget();
	}

	public void deleteGelCacheByIdIdx( long TenantId,
		long GelCacheId )
	{
		CFGenKbGelCachePKey pkey = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newPKey();
		pkey.setRequiredTenantId( TenantId );
		pkey.setRequiredGelCacheId( GelCacheId );
		ICFGenKbGelCacheObj obj = readGelCache( pkey );
		if( obj != null ) {
			ICFGenKbGelCacheEditObj editObj = (ICFGenKbGelCacheEditObj)obj.getEdit();
			boolean editStarted;
			if( editObj == null ) {
				editObj = (ICFGenKbGelCacheEditObj)obj.beginEdit();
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
		deepDisposeGelCacheByIdIdx( TenantId,
				GelCacheId );
	}

	public void deleteGelCacheByTenantIdx( long TenantId )
	{
		CFGenKbGelCacheByTenantIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newTenantIdxKey();
		key.setRequiredTenantId( TenantId );
		if( indexByTenantIdx == null ) {
			indexByTenantIdx = new HashMap< CFGenKbGelCacheByTenantIdxKey,
				Map< CFGenKbGelCachePKey, ICFGenKbGelCacheObj > >();
		}
		if( indexByTenantIdx.containsKey( key ) ) {
			Map<CFGenKbGelCachePKey, ICFGenKbGelCacheObj> dict = indexByTenantIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCache().deleteGelCacheByTenantIdx( schema.getAuthorization(),
				TenantId );
			Iterator<ICFGenKbGelCacheObj> iter = dict.values().iterator();
			ICFGenKbGelCacheObj obj;
			List<ICFGenKbGelCacheObj> toForget = new LinkedList<ICFGenKbGelCacheObj>();
			while( iter.hasNext() ) {
				obj = iter.next();
				toForget.add( obj );
			}
			iter = toForget.iterator();
			while( iter.hasNext() ) {
				obj = iter.next();
				obj.forget();
			}
			indexByTenantIdx.remove( key );
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCache().deleteGelCacheByTenantIdx( schema.getAuthorization(),
				TenantId );
		}
		deepDisposeGelCacheByTenantIdx( TenantId );
	}

	public void deleteGelCacheByAltIdx( long TenantId,
		String CacheName )
	{
		if( indexByAltIdx == null ) {
			indexByAltIdx = new HashMap< CFGenKbGelCacheByAltIdxKey,
				ICFGenKbGelCacheObj >();
		}
		CFGenKbGelCacheByAltIdxKey key = ((ICFGenKbSchema)schema.getBackingStore()).getFactoryGelCache().newAltIdxKey();
		key.setRequiredTenantId( TenantId );
		key.setRequiredCacheName( CacheName );
		ICFGenKbGelCacheObj obj = null;
		if( indexByAltIdx.containsKey( key ) ) {
			obj = indexByAltIdx.get( key );
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCache().deleteGelCacheByAltIdx( schema.getAuthorization(),
				TenantId,
				CacheName );
			obj.forget();
		}
		else {
			((ICFGenKbSchema)schema.getBackingStore()).getTableGelCache().deleteGelCacheByAltIdx( schema.getAuthorization(),
				TenantId,
				CacheName );
		}
		deepDisposeGelCacheByAltIdx( TenantId,
				CacheName );
	}
}
